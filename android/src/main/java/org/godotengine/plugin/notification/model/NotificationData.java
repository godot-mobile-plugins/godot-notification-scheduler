//
// © 2024-present https://github.com/cengiz-pz
//

package org.godotengine.plugin.notification.model;

import android.Manifest;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;

import java.util.Iterator;

import org.json.JSONObject;

import org.godotengine.godot.Dictionary;
import org.godotengine.plugin.notification.CancelNotificationReceiver;
import org.godotengine.plugin.notification.NotificationSchedulerPlugin;
import org.godotengine.plugin.notification.ResultActivity;


public class NotificationData {
	private static final String LOG_TAG = NotificationSchedulerPlugin.LOG_TAG + "::"
			+ NotificationData.class.getSimpleName();

	public static final String DATA_KEY_ID = "notification_id";
	public static final String DATA_KEY_CHANNEL_ID = "channel_id";
	public static final String DATA_KEY_TITLE = "title";
	public static final String DATA_KEY_CONTENT = "content";
	public static final String DATA_KEY_SMALL_ICON_NAME = "small_icon_name";
	public static final String DATA_KEY_LARGE_ICON_NAME = "large_icon_name";
	public static final String DATA_KEY_BIG_PICTURE_NAME = "big_picture_name";
	public static final String DATA_KEY_DELAY = "delay";
	public static final String DATA_KEY_DEEPLINK = "deeplink";
	public static final String DATA_KEY_INTERVAL = "interval";
	public static final String DATA_KEY_BADGE_COUNT = "badge_count";
	public static final String DATA_KEY_CUSTOM_DATA = "custom_data";

	public static final String OPTION_KEY_RESTART_APP = "restart_app";

	private static final String ICON_RESOURCE_TYPE = "drawable";

	private static final int DEFAULT_BITMAP_WIDTH = 512;
	private static final int DEFAULT_BITMAP_HEIGHT = 512;

	private Dictionary data;

	public NotificationData(Dictionary data) {
		this.data = data;
	}

	public NotificationData(JSONObject json) {
		this.data = new Dictionary();
		if (json.has(DATA_KEY_ID)) {
			data.put(DATA_KEY_ID, json.opt(DATA_KEY_ID));
		}
		if (json.has(DATA_KEY_CHANNEL_ID)) {
			data.put(DATA_KEY_CHANNEL_ID, json.opt(DATA_KEY_CHANNEL_ID));
		}
		if (json.has(DATA_KEY_TITLE)) {
			data.put(DATA_KEY_TITLE, json.opt(DATA_KEY_TITLE));
		}
		if (json.has(DATA_KEY_CONTENT)) {
			data.put(DATA_KEY_CONTENT, json.opt(DATA_KEY_CONTENT));
		}
		if (json.has(DATA_KEY_SMALL_ICON_NAME)) {
			data.put(DATA_KEY_SMALL_ICON_NAME, json.opt(DATA_KEY_SMALL_ICON_NAME));
		}
		if (json.has(DATA_KEY_LARGE_ICON_NAME)) {
			data.put(DATA_KEY_LARGE_ICON_NAME, json.opt(DATA_KEY_LARGE_ICON_NAME));
		}
		if (json.has(DATA_KEY_BIG_PICTURE_NAME)) {
			data.put(DATA_KEY_BIG_PICTURE_NAME, json.opt(DATA_KEY_BIG_PICTURE_NAME));
		}
		if (json.has(DATA_KEY_DELAY)) {
			data.put(DATA_KEY_DELAY, json.opt(DATA_KEY_DELAY));
		}
		if (json.has(DATA_KEY_DEEPLINK)) {
			data.put(DATA_KEY_DEEPLINK, json.opt(DATA_KEY_DEEPLINK));
		}
		if (json.has(DATA_KEY_INTERVAL)) {
			data.put(DATA_KEY_INTERVAL, json.opt(DATA_KEY_INTERVAL));
		}
		if (json.has(DATA_KEY_BADGE_COUNT)) {
			data.put(DATA_KEY_BADGE_COUNT, json.opt(DATA_KEY_BADGE_COUNT));
		}
		if (json.has(DATA_KEY_CUSTOM_DATA)) {
			Object customDataObj = json.opt(DATA_KEY_CUSTOM_DATA);
			if (customDataObj instanceof JSONObject) {
				JSONObject customDataJson = (JSONObject) customDataObj;
				if (customDataJson != null) {
					Dictionary customDataDict = new Dictionary();

					Iterator<String> keys = customDataJson.keys();
					while (keys.hasNext()) {
						String key = keys.next();
						customDataDict.put(key, customDataJson.opt(key));
					}

					data.put(DATA_KEY_CUSTOM_DATA, customDataDict);
				} else {
					Log.w(LOG_TAG, "Custom data bundle is null. Skipping.");
				}
			} else {
				Log.w(LOG_TAG, "Unexpected custom data type (" + customDataObj.getClass().getName() + "). Skipping.");
			}
		}
		if (json.has(OPTION_KEY_RESTART_APP)) {
			data.put(OPTION_KEY_RESTART_APP, json.opt(OPTION_KEY_RESTART_APP));
		}
	}

	public NotificationData(Intent intent) {
		this.data = new Dictionary();
		if (intent.hasExtra(DATA_KEY_ID)) {
			data.put(DATA_KEY_ID, intent.getIntExtra(DATA_KEY_ID, -1));
		}
		if (intent.hasExtra(DATA_KEY_CHANNEL_ID)) {
			data.put(DATA_KEY_CHANNEL_ID, intent.getStringExtra(DATA_KEY_CHANNEL_ID));
		}
		if (intent.hasExtra(DATA_KEY_TITLE)) {
			data.put(DATA_KEY_TITLE, intent.getStringExtra(DATA_KEY_TITLE));
		}
		if (intent.hasExtra(DATA_KEY_CONTENT)) {
			data.put(DATA_KEY_CONTENT, intent.getStringExtra(DATA_KEY_CONTENT));
		}
		if (intent.hasExtra(DATA_KEY_SMALL_ICON_NAME)) {
			data.put(DATA_KEY_SMALL_ICON_NAME, intent.getStringExtra(DATA_KEY_SMALL_ICON_NAME));
		}
		if (intent.hasExtra(DATA_KEY_LARGE_ICON_NAME)) {
			data.put(DATA_KEY_LARGE_ICON_NAME, intent.getStringExtra(DATA_KEY_LARGE_ICON_NAME));
		}
		if (intent.hasExtra(DATA_KEY_BIG_PICTURE_NAME)) {
			data.put(DATA_KEY_BIG_PICTURE_NAME, intent.getStringExtra(DATA_KEY_BIG_PICTURE_NAME));
		}
		if (intent.hasExtra(DATA_KEY_DELAY)) {
			data.put(DATA_KEY_DELAY, intent.getIntExtra(DATA_KEY_DELAY, -1));
		}
		if (intent.hasExtra(DATA_KEY_DEEPLINK)) {
			data.put(DATA_KEY_DEEPLINK, intent.getStringExtra(DATA_KEY_DEEPLINK));
		}
		if (intent.hasExtra(DATA_KEY_INTERVAL)) {
			data.put(DATA_KEY_INTERVAL, intent.getIntExtra(DATA_KEY_INTERVAL, -1));
		}
		if (intent.hasExtra(DATA_KEY_BADGE_COUNT)) {
			data.put(DATA_KEY_BADGE_COUNT, intent.getIntExtra(DATA_KEY_BADGE_COUNT, -1));
		}
		if (intent.hasExtra(DATA_KEY_CUSTOM_DATA)) {
			Bundle bundle = intent.getBundleExtra(DATA_KEY_CUSTOM_DATA);
			if (bundle != null) {
				Dictionary dict = new Dictionary();

				for (String key : bundle.keySet()) {
					@SuppressWarnings("deprecation")
					Object value = bundle.get(key);
					dict.put(key, value);
				}

				data.put(DATA_KEY_CUSTOM_DATA, dict);
			} else {
				Log.w(LOG_TAG, "Custom data bundle is null. Skipping.");
			}
		}
		if (intent.hasExtra(OPTION_KEY_RESTART_APP)) {
			data.put(OPTION_KEY_RESTART_APP, intent.getBooleanExtra(OPTION_KEY_RESTART_APP, true));
		}
	}

	public Integer getId() {
		return toInteger(data.get(DATA_KEY_ID));
	}

	public String getChannelId() {
		return (String) data.get(DATA_KEY_CHANNEL_ID);
	}

	public String getTitle() {
		return (String) data.get(DATA_KEY_TITLE);
	}

	public String getContent() {
		return (String) data.get(DATA_KEY_CONTENT);
	}

	public String getSmallIconName() {
		return (String) data.get(DATA_KEY_SMALL_ICON_NAME);
	}

	public boolean hasLargeIconName() {
		return data.containsKey(DATA_KEY_LARGE_ICON_NAME);
	}

	public String getLargeIconName() {
		return (String) data.get(DATA_KEY_LARGE_ICON_NAME);
	}

	public boolean hasBigPictureName() {
		return data.containsKey(DATA_KEY_BIG_PICTURE_NAME);
	}

	/**
	 * Name of a drawable resource to display as an expanded "big picture" image when the
	 * notification is expanded (see {@link androidx.core.app.NotificationCompat.BigPictureStyle}).
	 */
	public String getBigPictureName() {
		return (String) data.get(DATA_KEY_BIG_PICTURE_NAME);
	}

	/**
	 * How many seconds from now to schedule first notification
	 */
	public Integer getDelay() {
		return toInteger(data.get(DATA_KEY_DELAY));
	}

	public boolean hasDeeplink() {
		return data.containsKey(DATA_KEY_DEEPLINK);
	}

	/**
	 * URI to process as app link when notification opened
	 */
	public String getDeeplink() {
		return (String) data.get(DATA_KEY_DEEPLINK);
	}

	public boolean hasInterval() {
		return data.containsKey(DATA_KEY_INTERVAL);
	}

	/**
	 * Interval in seconds between each repeating notification
	 */
	public Integer getInterval() {
		return toInteger(data.get(DATA_KEY_INTERVAL));
	}

	public boolean hasBadgeCount() {
		return data.containsKey(DATA_KEY_BADGE_COUNT);
	}

	public Integer getBadgeCount() {
		return (data.containsKey(DATA_KEY_BADGE_COUNT)) ? toInteger(data.get(DATA_KEY_BADGE_COUNT)) : 0;
	}

	/**
	 * Safely convert Object to Integer, handling both Integer and Long types
	 */
	private Integer toInteger(Object value) {
		if (value == null) {
			return null;
		}
		if (value instanceof Integer) {
			return (Integer) value;
		}
		if (value instanceof Long) {
			return ((Long) value).intValue();
		}
		if (value instanceof Number) {
			return ((Number) value).intValue();
		}
		Log.w(LOG_TAG, "Unexpected numeric type: " + value.getClass().getName());
		return null;
	}

	public boolean hasCustomData() {
		return data.containsKey(DATA_KEY_CUSTOM_DATA);
	}

	public Bundle getCustomDataBundle() {
		Bundle bundle = new Bundle();
		Object customDataObj = data.get(DATA_KEY_CUSTOM_DATA);

		if (customDataObj instanceof Dictionary) {
			Dictionary dict = (Dictionary) customDataObj;

			for (Object rawKey : dict.keySet()) {
				// Ensure key is a String
				if (!(rawKey instanceof String)) {
					Log.w(LOG_TAG, "Skipping entry: key is not a String (" +
							(rawKey != null ? rawKey.getClass().getName() : "null") + ")");
					continue;
				}

				String key = (String) rawKey;
				Object value = dict.get(key);

				if (value == null) {
					Log.w(LOG_TAG, "Skipping entry for key '" + key + "': value is null");
					continue;
				}

				// Accept supported types
				if (value instanceof Boolean) {
					bundle.putBoolean(key, (Boolean) value);
				} else if (value instanceof Integer) {
					bundle.putInt(key, (Integer) value);
				} else if (value instanceof Long) {
					bundle.putLong(key, (Long) value);
				} else if (value instanceof Float) {
					bundle.putFloat(key, (Float) value);
				} else if (value instanceof Double) {
					bundle.putDouble(key, (Double) value);
				} else if (value instanceof String) {
					bundle.putString(key, (String) value);
				} else {
					Log.w(LOG_TAG, "Skipping key '" + key + "': unsupported value type " + value.getClass().getName());
				}
			}
		}

		return bundle;
	}

	/**
	 * If enabled, app will be restarted when notification is opened
	 */
	public boolean hasRestartAppOption() {
		return data.containsKey(OPTION_KEY_RESTART_APP);
	}

	public void populateIntent(Intent intent) {
		intent.putExtra(DATA_KEY_ID, this.getId());
		intent.putExtra(DATA_KEY_CHANNEL_ID, this.getChannelId());
		intent.putExtra(DATA_KEY_TITLE, this.getTitle());
		intent.putExtra(DATA_KEY_CONTENT, this.getContent());
		intent.putExtra(DATA_KEY_DELAY, this.getDelay());
		intent.putExtra(DATA_KEY_SMALL_ICON_NAME, this.getSmallIconName());

		if (this.hasLargeIconName()) {
			intent.putExtra(DATA_KEY_LARGE_ICON_NAME, this.getLargeIconName());
		}

		if (this.hasBigPictureName()) {
			intent.putExtra(DATA_KEY_BIG_PICTURE_NAME, this.getBigPictureName());
		}

		if (this.hasInterval()) {
			intent.putExtra(DATA_KEY_INTERVAL, this.getInterval());
		}

		if (this.hasDeeplink()) {
			intent.putExtra(DATA_KEY_DEEPLINK, this.getDeeplink());
		}

		if (this.getBadgeCount() > 0) {
			intent.putExtra(DATA_KEY_BADGE_COUNT, this.getBadgeCount());
		}

		if (this.hasCustomData()) {
			intent.putExtra(DATA_KEY_CUSTOM_DATA, this.getCustomDataBundle());
		}

		if (this.hasRestartAppOption()) {
			intent.putExtra(OPTION_KEY_RESTART_APP, true);
		}
	}

	public boolean isValid() {
		return data.containsKey(DATA_KEY_ID) &&
				data.containsKey(DATA_KEY_CHANNEL_ID) &&
				data.containsKey(DATA_KEY_TITLE) &&
				data.containsKey(DATA_KEY_CONTENT) &&
				data.containsKey(DATA_KEY_SMALL_ICON_NAME) &&
				data.containsKey(DATA_KEY_DELAY);
	}

	public Notification buildNotification(Context context) {
		if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) {
			Log.w(LOG_TAG, "buildNotification():: unable to process notification as current SDK is " +
					Build.VERSION.SDK_INT + " and required SDK is " + Build.VERSION_CODES.M);
			return null;
		}

		if (Build.VERSION.SDK_INT > Build.VERSION_CODES.TIRAMISU &&
				ActivityCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) !=
						PackageManager.PERMISSION_GRANTED) {
			Log.w(LOG_TAG, "buildNotification():: unable to build notification as "
					+ Manifest.permission.POST_NOTIFICATIONS
					+ " permission is not granted");
			return null;
		}

		Intent notificationActionIntent = new Intent(context, ResultActivity.class);
		notificationActionIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK
				| Intent.FLAG_ACTIVITY_NO_HISTORY);
		this.populateIntent(notificationActionIntent);

		Intent onDismissIntent = new Intent(context, CancelNotificationReceiver.class);
		this.populateIntent(onDismissIntent);
		PendingIntent onDismissPendingIntent = PendingIntent.getBroadcast(context, 0, onDismissIntent,
				PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
		Log.i(LOG_TAG, String.format("%s():: received notification id:'%d' - channel id:%s - title:'%s' - "
				+ "content:'%s' - small icon name:'%s",
				"onReceive", this.getId(), this.getChannelId(), this.getTitle(), this.getContent(),
				this.getSmallIconName()));

		PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, notificationActionIntent,
				PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

		NotificationCompat.Builder notificationBuilder = new NotificationCompat.Builder(context, this.getChannelId())
				.setSmallIcon(resolveSmallIconId(context, this.getSmallIconName()))
				.setContentTitle(this.getTitle())
				.setContentText(this.getContent())
				.setPriority(NotificationCompat.PRIORITY_DEFAULT)
				.setVisibility(NotificationCompat.VISIBILITY_PUBLIC)
				.setContentIntent(pendingIntent)
				.setDeleteIntent(onDismissPendingIntent)
				.setAutoCancel(true);

		if (this.hasLargeIconName()) {
			Bitmap largeIconBitmap = loadBitmapFromDrawable(context, this.getLargeIconName());
			if (largeIconBitmap != null) {
				notificationBuilder.setLargeIcon(largeIconBitmap);
			}
		}

		if (this.hasBigPictureName()) {
			Bitmap bigPictureBitmap = loadBitmapFromDrawable(context, this.getBigPictureName());
			if (bigPictureBitmap != null) {
				// Show the image when the notification is expanded. The large icon (if any) is
				// hidden in the expanded view so the picture isn't shown twice.
				notificationBuilder.setStyle(new NotificationCompat.BigPictureStyle()
						.bigPicture(bigPictureBitmap)
						.bigLargeIcon((Bitmap) null));
			} else {
				Log.w(LOG_TAG, "Could not apply big picture style using: " + this.getBigPictureName());
			}
		}

		if (this.hasBadgeCount()) {
			notificationBuilder.setNumber(this.getBadgeCount());
		}

		return notificationBuilder.build();
	}

	/**
	 * Resolves the notification's small icon. Android rejects a notification without a valid small icon,
	 * which would crash the receiver, so a missing drawable falls back to the app's icon, and to a system
	 * icon if the app has none.
	 *
	 * @param context Context used to resolve the package's resources
	 * @param iconName name of the drawable resource (without file extension)
	 * @return a non-zero drawable resource ID
	 */
	static int resolveSmallIconId(Context context, String iconName) {
		int iconId = (iconName == null || iconName.isEmpty())
				? 0
				: context.getResources().getIdentifier(iconName, ICON_RESOURCE_TYPE, context.getPackageName());
		if (iconId != 0) {
			return iconId;
		}

		Log.e(LOG_TAG, "Small icon drawable '" + iconName + "' not found; using the app icon instead. Check that "
				+ "the plugin's assets directory exists in the project when exporting.");
		ApplicationInfo applicationInfo = context.getApplicationInfo();
		if (applicationInfo != null && applicationInfo.icon != 0) {
			return applicationInfo.icon;
		}

		return android.R.drawable.ic_popup_reminder;
	}

	/**
	 * Loads a drawable resource by name and converts it to a {@link Bitmap}. Used for both the
	 * notification's large icon and its optional big picture image.
	 *
	 * @param context Context used to resolve the package's resources
	 * @param drawableName name of the drawable resource (without file extension)
	 * @return the loaded Bitmap, or {@code null} if the resource could not be found or loaded
	 */
	private Bitmap loadBitmapFromDrawable(Context context, String drawableName) {
		Resources resources = context.getResources();
		int resourceId = resources.getIdentifier(drawableName, ICON_RESOURCE_TYPE, context.getPackageName());

		if (resourceId == 0) {
			Log.w(LOG_TAG, "Drawable resource ID not found for name: " + drawableName);
			return null;
		}

		// Use Context to load the drawable (supports Vectors correctly)
		Drawable drawable = null;
		try {
			drawable = context.getDrawable(resourceId);
		} catch (Resources.NotFoundException e) {
			Log.w(LOG_TAG, "Resource not found for drawable: " + drawableName);
		}

		if (drawable == null) {
			Log.w(LOG_TAG, "Could not load drawable: " + drawableName);
			return null;
		}

		return drawableToBitmap(drawable);
	}

	private Bitmap drawableToBitmap(Drawable drawable) {
		if (drawable instanceof BitmapDrawable) {
			return ((BitmapDrawable) drawable).getBitmap();
		}

		// Handle VectorDrawables and other XML drawables
		int width = drawable.getIntrinsicWidth();
		int height = drawable.getIntrinsicHeight();

		// Default to a square if intrinsic size is missing (edge case for some XML shapes)
		if (width <= 0 || height <= 0) {
			width = DEFAULT_BITMAP_WIDTH;
			height = DEFAULT_BITMAP_HEIGHT;
		}

		Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
		Canvas canvas = new Canvas(bitmap);
		drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
		drawable.draw(canvas);
		return bitmap;
	}

	public Dictionary getRawData() {
		return data;
	}
}
