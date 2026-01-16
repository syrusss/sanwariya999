package com.sanwariya999.Utils;

import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public final class BitmapUtils {

    private BitmapUtils() {}

    public static Bitmap decodeSampledFromUri(Context context, Uri uri, int reqWidth, int reqHeight) throws IOException {
        ContentResolver resolver = context.getContentResolver();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        InputStream boundsStream = null;
        try {
            boundsStream = resolver.openInputStream(uri);
            if (boundsStream == null) throw new FileNotFoundException("Cannot open uri: " + uri);
            BitmapFactory.decodeStream(boundsStream, null, options);
        } finally {
            if (boundsStream != null) boundsStream.close();
        }

        options.inSampleSize = calculateInSampleSize(options, reqWidth, reqHeight);
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;

        InputStream decodeStream = null;
        try {
            decodeStream = resolver.openInputStream(uri);
            if (decodeStream == null) throw new FileNotFoundException("Cannot open uri: " + uri);
            return BitmapFactory.decodeStream(decodeStream, null, options);
        } finally {
            if (decodeStream != null) decodeStream.close();
        }
    }

    public static int calculateInSampleSize(BitmapFactory.Options options, int reqWidth, int reqHeight) {
        int height = options.outHeight;
        int width = options.outWidth;
        int inSampleSize = 1;

        if (height > reqHeight || width > reqWidth) {
            final int halfHeight = height / 2;
            final int halfWidth = width / 2;

            while ((halfHeight / inSampleSize) >= reqHeight && (halfWidth / inSampleSize) >= reqWidth) {
                inSampleSize *= 2;
            }
        }
        return inSampleSize;
    }
}


