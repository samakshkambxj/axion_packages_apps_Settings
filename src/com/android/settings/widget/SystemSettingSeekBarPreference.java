/*
 * Copyright (C) 2026 AxionOS
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.settings.widget;

import android.content.Context;
import android.os.UserHandle;
import android.provider.Settings;
import android.util.AttributeSet;

/**
 * A {@link SeekBarPreference} that stores its progress in {@link Settings.System}.
 *
 * <p>Replaces the Lunaris-only {@code SystemSettingSeekBarPreference} used by the upstream scroll
 * bounce screen. {@code android:defaultValue} is honoured as the fallback for the system setting
 * instead of the preference progress, which starts at zero.
 */
public class SystemSettingSeekBarPreference extends SeekBarPreference {

    public SystemSettingSeekBarPreference(
            Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
    }

    public SystemSettingSeekBarPreference(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public SystemSettingSeekBarPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public SystemSettingSeekBarPreference(Context context) {
        super(context);
    }

    @Override
    protected void onSetInitialValue(boolean restoreValue, Object defaultValue) {
        final int fallback = defaultValue instanceof Integer ? (Integer) defaultValue : getProgress();
        final int value = restoreValue
                ? Settings.System.getIntForUser(getContext().getContentResolver(), getKey(),
                        fallback, UserHandle.USER_CURRENT)
                : fallback;
        setProgress(value);
    }

    @Override
    protected int getPersistedInt(int defaultReturnValue) {
        return Settings.System.getIntForUser(getContext().getContentResolver(), getKey(),
                defaultReturnValue, UserHandle.USER_CURRENT);
    }

    @Override
    protected boolean persistInt(int value) {
        return Settings.System.putIntForUser(getContext().getContentResolver(), getKey(), value,
                UserHandle.USER_CURRENT);
    }
}
