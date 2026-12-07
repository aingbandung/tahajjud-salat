import type { CapacitorConfig } from '@capacitor/cli';

const config: CapacitorConfig = {
  appId: 'org.academyofislam.tahajjudsalat',
  appName: 'Tahajjud Salat',
  webDir: 'dist',
  android: {
    path: '.',
    allowMixedContent: true,
  },
};

export default config;
