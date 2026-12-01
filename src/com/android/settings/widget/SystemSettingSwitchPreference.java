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

import androidx.preference.SwitchPreferenceCompat;

/**
 * A {@link SwitchPreferenceCompat} that stores its value in {@link Settings.System}.
 *
 * <p>Replaces the Lunaris-only {@code SystemSettingSwitchPreference} used by the upstream scroll
 * bounce screen so that the value is readable by SystemUI without depending on a self-removing
 * preference implementation.
 */
public class SystemSettingSwitchPreference extends SwitchPreferenceCompat {

    public SystemSettingSwitchPreference(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public SystemSettingSwitchPreference(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    public SystemSettingSwitchPreference(Context context) {
        super(context);
    }

    @Override
    protected boolean getPersistedBoolean(boolean defaultReturnValue) {
        return Settings.System.getIntForUser(getContext().getContentResolver(), getKey(),
                defaultReturnValue ? 1 : 0, UserHandle.USER_CURRENT) != 0;
    }

    @Override
    protected boolean persistBoolean(boolean value) {
        if (!shouldPersist()) {
            return false;
        }
        Settings.System.putIntForUser(getContext().getContentResolver(), getKey(),
                value ? 1 : 0, UserHandle.USER_CURRENT);
        return true;
    }
}
