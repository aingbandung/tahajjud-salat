package org.AcademyOfIslam.TahajjudSalat.utils;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import org.AcademyOfIslam.TahajjudSalat.bean.ButtonBean;
import org.AcademyOfIslam.TahajjudSalat.bean.Category;
import org.AcademyOfIslam.TahajjudSalat.bean.Components;
import org.AcademyOfIslam.TahajjudSalat.bean.Details;
import org.AcademyOfIslam.TahajjudSalat.bean.Download;
import org.AcademyOfIslam.TahajjudSalat.bean.NameOf;
import org.AcademyOfIslam.TahajjudSalat.bean.SubNameOf;


public class DatabaseUtils extends SQLiteOpenHelper {
    private static final String DB_NAME = "TahajjutSalat";
    private static final String DB_PATH = "/data/data/org.AcademyOfIslam.TahajjudSalat/databases/";
    private String TAG;
    private final Context context;
    private SQLiteDatabase myDataBase;

    public DatabaseUtils(Context context) {
        super(context, DB_NAME, (SQLiteDatabase.CursorFactory) null, 1);
        this.TAG = "TAG";
        this.context = context;
    }

    @Override
    public void onCreate(SQLiteDatabase arg0) {
    }

    @Override
    public void onUpgrade(SQLiteDatabase arg0, int arg1, int arg2) {
    }

    @Override
    public synchronized void close() {
        if (this.myDataBase != null) {
            this.myDataBase.close();
        }
        super.close();
    }

    public void checkAndCopyDatabase() {
        boolean dbExist = checkDataBase();
        if (dbExist) {
            Log.d(this.TAG, "database already exist!");
            return;
        }
        getReadableDatabase();
        try {
            copyDataBase();
        } catch (IOException e) {
            Log.d(this.TAG, "Error copying database");
        }
    }

    private boolean checkDataBase() {
        File dbFile = new File("/data/data/org.AcademyOfIslam.TahajjudSalat/databases/TahajjutSalat");
        return dbFile.exists();
    }

    private void copyDataBase() throws IOException {
        InputStream myInput = this.context.getAssets().open(DB_NAME);
        OutputStream myOutput = new FileOutputStream("/data/data/org.AcademyOfIslam.TahajjudSalat/databases/TahajjutSalat");
        byte[] buffer = new byte[1024];
        while (true) {
            int length = myInput.read(buffer);
            if (length > 0) {
                myOutput.write(buffer, 0, length);
            } else {
                myOutput.flush();
                myOutput.close();
                myInput.close();
                return;
            }
        }
    }

    public void openDataBase() throws SQLException {
        this.myDataBase = SQLiteDatabase.openDatabase("/data/data/org.AcademyOfIslam.TahajjudSalat/databases/TahajjutSalat", null, 0);
    }

    public Cursor queryData(String query) throws SQLException {
        Cursor cursor = this.myDataBase.rawQuery(query, null);
        return cursor;
    }

    public long insertDB(String talbleName, ContentValues contentValues) {
        return this.myDataBase.insert(talbleName, null, contentValues);
    }

    public Download getDownloadById(int id) {
        Download download = new Download();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM download WHERE id = " + id);
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        download.setFileName(c.getString(0));
                        download.setId(c.getInt(1));
                        download.setName(c.getString(2));
                        download.setUrl(c.getString(3));
                        download.setIsDownload(c.getString(4));
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return download;
    }

    public List<Download> getAllDownloadList() {
        List<Download> downloadList = new ArrayList<>();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM download");
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        Download download = new Download();
                        download.setFileName(c.getString(0));
                        download.setId(c.getInt(1));
                        download.setName(c.getString(2));
                        download.setUrl(c.getString(3));
                        download.setIsDownload(c.getString(4));
                        downloadList.add(download);
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return downloadList;
    }

    public void updateDownload(Download download) {
        try {
            checkAndCopyDatabase();
            openDataBase();
            ContentValues args = new ContentValues();
            args.put("file_name", download.getFileName());
            args.put("id", Integer.valueOf(download.getId()));
            args.put("name", download.getName());
            args.put("url", download.getUrl());
            args.put("is_download", download.getIsDownload());
            this.myDataBase.update("download", args, "id=" + download.getId(), null);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close();
        }
    }

    public Details getDetailById(int id) {
        Details details = new Details();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM detail WHERE id=" + id);
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        details.setCount(c.getInt(0));
                        details.setIsBookMark(c.getString(1));
                        details.setName(c.getString(2));
                        details.setId(c.getInt(3));
                        details.setCategoryId(c.getInt(4));
                        details.setDownloadId(c.getInt(5));
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return details;
    }

    public List<Details> getDetailListByCategoryId(int id) {
        List<Details> detailList = new ArrayList<>();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM detail WHERE category_id=" + id);
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        Details details = new Details();
                        details.setCount(c.getInt(0));
                        details.setIsBookMark(c.getString(1));
                        details.setName(c.getString(2));
                        details.setId(c.getInt(3));
                        details.setCategoryId(c.getInt(4));
                        details.setDownloadId(c.getInt(5));
                        detailList.add(details);
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return detailList;
    }

    public Details getDetailByCategoryId(int id) {
        Details details = new Details();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM detail WHERE category_id=" + id);
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        details.setCount(c.getInt(0));
                        details.setIsBookMark(c.getString(1));
                        details.setName(c.getString(2));
                        details.setId(c.getInt(3));
                        details.setCategoryId(c.getInt(4));
                        details.setDownloadId(c.getInt(5));
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return details;
    }

    public int updateBookMarkByDetail(Details details) {
        try {
            checkAndCopyDatabase();
            openDataBase();
            if (isExistValue("detail", "id", details.getId())) {
                return 0;
            }
            details.setIsBookMark("true");
            ContentValues args = new ContentValues();
            args.put("is_bookmark", details.getIsBookMark());
            args.put("count", Integer.valueOf(details.getCount()));
            args.put("name", details.getName());
            args.put("id", Integer.valueOf(details.getId()));
            args.put("category_id", Integer.valueOf(details.getCategoryId()));
            args.put("download_id", Integer.valueOf(details.getDownloadId()));
            this.myDataBase.update("detail", args, "id=" + details.getId(), null);
            return 1;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close();
        }        return 0; // restored: decompiler dropped the fall-through return after the catch
    }

    public boolean isExistValue(String table, String column, int value) {
        boolean result = false;
        try {
            Cursor c = queryData("select * from " + table + " where " + column + " = " + value + " and is_bookmark = \"true\"");
            if (c == null) {
                return false;
            }
            result = c.moveToFirst();
            c.close();
            return result;
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
            return result;
        }
    }

    public boolean isExistValue(String table, String column, String value) {
        boolean result = false;
        try {
            Cursor c = queryData("select * from " + table + " where " + column + " = '" + value + "'");
            if (c == null) {
                return false;
            }
            result = c.moveToFirst();
            c.close();
            return result;
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
            return result;
        }
    }

    public Category getCategoryById(int id) {
        Category category = new Category();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM category WHERE id = " + id);
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        category.setId(id);
                        category.setIsBookMark(c.getString(0));
                        category.setName(c.getString(3));
                        category.setParentId(1);
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return category;
    }

    public ButtonBean getButtonBeanById(int id) {
        ButtonBean buttonBean = new ButtonBean();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM button WHERE id = " + id);
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        buttonBean.setGotoIndext(c.getInt(0));
                        buttonBean.setGoTo(c.getInt(1));
                        buttonBean.setId(c.getInt(2));
                        buttonBean.setName(c.getString(3));
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return buttonBean;
    }

    public List<Category> getAllRootCategory() {
        List<Category> categoryList = new ArrayList<>();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM category");
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        Category category = new Category();
                        category.setId(c.getInt(2));
                        category.setIsBookMark(c.getString(0));
                        category.setName(c.getString(3));
                        category.setParentId(1);
                        categoryList.add(category);
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return categoryList;
    }

    public List<Details> getAllDetailStepByStep() {
        List<Details> detailList = new ArrayList<>();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM detail WHERE category_id = 3");
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        Details details = new Details();
                        details.setCount(c.getInt(0));
                        details.setIsBookMark(c.getString(1));
                        details.setName(c.getString(2));
                        details.setId(c.getInt(3));
                        details.setCategoryId(c.getInt(4));
                        details.setDownloadId(c.getInt(5));
                        detailList.add(details);
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return detailList;
    }

    public List<Details> getAllDetailAboutTahajjud() {
        List<Details> detailList = new ArrayList<>();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM detail WHERE category_id > 3");
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        Details details = new Details();
                        details.setCount(c.getInt(0));
                        details.setIsBookMark(c.getString(1));
                        details.setName(c.getString(2));
                        details.setId(c.getInt(3));
                        details.setCategoryId(c.getInt(4));
                        details.setDownloadId(c.getInt(5));
                        detailList.add(details);
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return detailList;
    }

    public List<Details> getAllBookMark() {
        List<Details> detailList = new ArrayList<>();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM detail WHERE is_bookmark=\"true\"");
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        Details details = new Details();
                        details.setCount(c.getInt(0));
                        details.setIsBookMark(c.getString(1));
                        details.setName(c.getString(2));
                        details.setId(c.getInt(3));
                        details.setCategoryId(c.getInt(4));
                        details.setDownloadId(c.getInt(5));
                        detailList.add(details);
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return detailList;
    }

    public void deleteBookMark(Details details) {
        try {
            checkAndCopyDatabase();
            openDataBase();
            details.setIsBookMark("");
            ContentValues args = new ContentValues();
            args.put("is_bookmark", details.getIsBookMark());
            args.put("name", details.getName());
            args.put("count", Integer.valueOf(details.getCount()));
            args.put("id", Integer.valueOf(details.getId()));
            args.put("category_id", Integer.valueOf(details.getCategoryId()));
            args.put("download_id", Integer.valueOf(details.getDownloadId()));
            this.myDataBase.update("detail", args, "id=" + details.getId(), null);
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            close();
        }
    }

    public List<Components> getAllComponentsListByDetailId(int detailId) {
        List<Components> componentList = new ArrayList<>();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM components WHERE detail_id=" + detailId);
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        Components components = new Components();
                        components.setId(c.getInt(5));
                        components.setDetailId(c.getInt(6));
                        components.setContent(c.getString(7));
                        components.setType(c.getString(8));
                        components.setButtonId(c.getInt(4));
                        components.setTitle(c.getString(3));
                        components.setFont(c.getString(2));
                        components.setAfterFont(c.getString(0));
                        components.setAfterWord(c.getString(1));
                        componentList.add(components);
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return componentList;
    }

    public List<Details> searchCategory(String content) {
        List<Details> detailsList = new ArrayList<>();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM detail WHERE name LIKE '%" + content + "%'");
            boolean isAdd = true;
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        Details details = new Details();
                        details.setCount(c.getInt(0));
                        details.setIsBookMark(c.getString(1));
                        details.setName(c.getString(2));
                        details.setId(c.getInt(3));
                        details.setCategoryId(c.getInt(4));
                        details.setDownloadId(c.getInt(5));
                        if (isAdd || details.getCategoryId() != 2) {
                            if (details.getCategoryId() == 2) {
                                isAdd = false;
                            }
                            detailsList.add(details);
                        }
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return detailsList;
    }

    public List<NameOf> getAllNameOf() {
        List<NameOf> nameOfList = new ArrayList<>();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM nameof");
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        NameOf nameof = new NameOf();
                        nameof.setId(c.getInt(0));
                        nameof.setTitle(c.getString(1));
                        nameOfList.add(nameof);
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return nameOfList;
    }

    public NameOf getNameOfById(int id) {
        NameOf nameof = new NameOf();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM nameof WHERE id ='" + id + "'");
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        nameof.setId(c.getInt(0));
                        nameof.setTitle(c.getString(1));
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return nameof;
    }

    public int addNameOf(NameOf nameOf) {
        try {
            checkAndCopyDatabase();
            openDataBase();
            ContentValues inititalValues = new ContentValues();
            inititalValues.put("title", nameOf.getTitle());
            return (int) this.myDataBase.insert("nameof", null, inititalValues);
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
            return 0;
        } finally {
            close();
        }
    }

    public List<SubNameOf> getAllSubNameOfByNameOfId(int id) {
        List<SubNameOf> nameOfList = new ArrayList<>();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM sub_nameof WHERE nameof_id = " + id);
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        SubNameOf nameof = new SubNameOf();
                        nameof.setId(c.getInt(0));
                        nameof.setNameOfId(c.getInt(1));
                        nameof.setTitle(c.getString(2));
                        nameOfList.add(nameof);
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return nameOfList;
    }

    public int addSubNameOf(SubNameOf nameOf) {
        try {
            checkAndCopyDatabase();
            openDataBase();
            ContentValues inititalValues = new ContentValues();
            inititalValues.put("nameof_id", Integer.valueOf(nameOf.getNameOfId()));
            inititalValues.put("title", nameOf.getTitle());
            this.myDataBase.insert("sub_nameof", null, inititalValues);
            return 0;
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
            return 0;
        } finally {
            close();
        }
    }

    public int updateSubNameOf(SubNameOf nameOf) {
        try {
            checkAndCopyDatabase();
            openDataBase();
            ContentValues inititalValues = new ContentValues();
            inititalValues.put("id", Integer.valueOf(nameOf.getId()));
            inititalValues.put("nameof_id", Integer.valueOf(nameOf.getNameOfId()));
            inititalValues.put("title", nameOf.getTitle());
            this.myDataBase.update("sub_nameof", inititalValues, "id=" + nameOf.getId(), null);
            return 0;
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
            return 0;
        } finally {
            close();
        }
    }

    public SubNameOf getSubNameOfById(int id) {
        SubNameOf nameof = new SubNameOf();
        try {
            checkAndCopyDatabase();
            openDataBase();
            Cursor c = queryData("SELECT * FROM sub_nameof WHERE id = " + id);
            if (c != null) {
                if (c.moveToFirst()) {
                    do {
                        nameof.setId(c.getInt(0));
                        nameof.setNameOfId(c.getInt(1));
                        nameof.setTitle(c.getString(2));
                    } while (c.moveToNext());
                }
                c.close();
            }
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
        return nameof;
    }

    public void deleteNameOfById(int id) {
        try {
            checkAndCopyDatabase();
            openDataBase();
            this.myDataBase.delete("nameof", "id='" + id + "'", null);
            this.myDataBase.delete("sub_nameof", "nameof_id='" + id + "'", null);
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
    }

    public void deleteSubNamOfById(int id) {
        try {
            checkAndCopyDatabase();
            openDataBase();
            this.myDataBase.delete("sub_nameof", "id='" + id + "'", null);
        } catch (SQLException e) {
            Log.d(this.TAG, "Query error!");
        } finally {
            close();
        }
    }
}
