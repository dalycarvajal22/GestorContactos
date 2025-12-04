package com.dalyanacarvajal.moneytracker.data.database;

import androidx.room.TypeConverter;
import com.dalyanacarvajal.moneytracker.data.models.Transaction;
import java.util.Date;

public class Converters {

    @TypeConverter
    public static Date fromTimestamp(Long value) {
        return value == null ? null : new Date(value);
    }

    @TypeConverter
    public static Long dateToTimestamp(Date date) {
        return date == null ? null : date.getTime();
    }

    @TypeConverter
    public static Transaction.TransactionType fromTransactionType(String value) {
        return value == null ? null : Transaction.TransactionType.valueOf(value);
    }

    @TypeConverter
    public static String transactionTypeToString(Transaction.TransactionType type) {
        return type == null ? null : type.name();
    }
}
