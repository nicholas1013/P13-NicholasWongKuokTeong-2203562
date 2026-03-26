package my.edu.utar.passwordmanager;

import android.content.Context;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Password.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {

    public abstract PasswordDao passwordDao();

    private static AppDatabase instance;

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                            AppDatabase.class, "password_db")
                    .fallbackToDestructiveMigration()
                    .allowMainThreadQueries() // only for small apps
                    .build();
        }
        return instance;
    }
}
