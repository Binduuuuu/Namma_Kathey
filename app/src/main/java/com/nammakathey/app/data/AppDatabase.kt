package com.nammakathey.app.data

import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "hero_progress")
data class HeroProgressEntity(
    @PrimaryKey val heroId: String,
    val completed: Boolean,
    val bestScore: Int,
    val xpEarned: Int,
    val badge: String?
)

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val email: String,
    val username: String,
    val password: String,
    val ageCategory: String,
    val preferredLanguage: String,
    val profileImageUri: String?
)

@Dao
interface ProgressDao {
    @Query("SELECT * FROM hero_progress")
    fun observeAll(): Flow<List<HeroProgressEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(progress: HeroProgressEntity)
}

@Dao
interface UserDao {
    @Query("SELECT * FROM users LIMIT 1")
    fun observeCurrentUser(): Flow<UserEntity?>

    @Query("SELECT * FROM users WHERE email = :login OR username = :login LIMIT 1")
    suspend fun findByLogin(login: String): UserEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(user: UserEntity)

    @Query("UPDATE users SET profileImageUri = :uri WHERE email = :email")
    suspend fun updateProfileImage(email: String, uri: String?)
}

@Database(entities = [HeroProgressEntity::class, UserEntity::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun progressDao(): ProgressDao
    abstract fun userDao(): UserDao
}
