import fs from 'node:fs';
import path from 'node:path';

const rootDir = process.cwd();
const androidDir = path.join(rootDir, 'android');
const appDir = path.join(androidDir, 'app');
const resDir = path.join(appDir, 'src', 'main', 'res');
const manifestPath = path.join(appDir, 'src', 'main', 'AndroidManifest.xml');
const buildGradlePath = path.join(appDir, 'build.gradle');
const iconSource = path.join(rootDir, 'public', 'assets', 'images', 'icon.png');
const pkgJson = JSON.parse(fs.readFileSync(path.join(rootDir, 'package.json'), 'utf8'));

if (!fs.existsSync(androidDir)) {
  console.error('Android project directory not found. Run "npx cap add android" first.');
  process.exit(1);
}

// 1. Apply Tahajjud Salat app icon across all mipmap densities
if (fs.existsSync(iconSource) && fs.existsSync(resDir)) {
  const anyDpiDir = path.join(resDir, 'mipmap-anydpi-v26');
  if (fs.existsSync(anyDpiDir)) {
    fs.rmSync(anyDpiDir, { recursive: true, force: true });
  }

  for (const entry of fs.readdirSync(resDir)) {
    if (!entry.startsWith('mipmap-')) continue;
    const mipmapDir = path.join(resDir, entry);
    if (!fs.statSync(mipmapDir).isDirectory()) continue;

    for (const fileName of ['ic_launcher.png', 'ic_launcher_round.png', 'ic_launcher_foreground.png']) {
      const target = path.join(mipmapDir, fileName);
      if (fs.existsSync(target) || fileName !== 'ic_launcher_foreground.png') {
        fs.copyFileSync(iconSource, target);
      }
    }
  }
  console.log('Applied app icon from public/assets/images/icon.png');
}

// 2. Enable cleartext traffic in AndroidManifest.xml so bundled HTTP audio links work
if (fs.existsSync(manifestPath)) {
  let manifest = fs.readFileSync(manifestPath, 'utf8');
  if (!manifest.includes('android:usesCleartextTraffic')) {
    manifest = manifest.replace(
      '<application',
      '<application\n        android:usesCleartextTraffic="true"'
    );
    fs.writeFileSync(manifestPath, manifest, 'utf8');
    console.log('Enabled usesCleartextTraffic in AndroidManifest.xml');
  }
}

// 3. Configure versionName, versionCode, and optional release signing via env vars
if (fs.existsSync(buildGradlePath)) {
  let gradle = fs.readFileSync(buildGradlePath, 'utf8');
  const versionName = pkgJson.version || '1.0.0';
  const versionCode = Number.parseInt(process.env.ANDROID_VERSION_CODE || process.env.GITHUB_RUN_NUMBER || '1', 10) || 1;

  gradle = gradle.replace(/versionCode\s+\d+/, `versionCode ${versionCode}`);
  gradle = gradle.replace(/versionName\s+"[^"]*"/, `versionName "${versionName}"`);

  if (!gradle.includes('KEYSTORE_FILE')) {
    const signingBlock = `
    signingConfigs {
        release {
            if (System.getenv("KEYSTORE_FILE")) {
                storeFile file(System.getenv("KEYSTORE_FILE"))
                storePassword System.getenv("KEYSTORE_PASSWORD")
                keyAlias System.getenv("KEY_ALIAS")
                keyPassword System.getenv("KEY_PASSWORD")
            }
        }
    }
    buildTypes {`;
    gradle = gradle.replace(/\n\s*buildTypes\s*\{/, signingBlock);
    gradle = gradle.replace(
      /(release\s*\{[\s\S]*?)(minifyEnabled\s+\w+)/,
      `$1if (System.getenv("KEYSTORE_FILE")) {\n                signingConfig signingConfigs.release\n            }\n            $2`
    );
  }

  fs.writeFileSync(buildGradlePath, gradle, 'utf8');
  console.log(`Configured build.gradle (versionName=${versionName}, versionCode=${versionCode})`);
}
