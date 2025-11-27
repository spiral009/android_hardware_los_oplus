<<<<<<< HEAD
package com.oplus.uifirst;

public class OplusUIFirstManager {
    
    private static OplusUIFirstManager sOplusUIFirstManager = null;

    public static OplusUIFirstManager getInstance() {
        if (sOplusUIFirstManager == null) {
            sOplusUIFirstManager = new OplusUIFirstManager();
        }
        return sOplusUIFirstManager;
    }

    public void setUxThreadValue(int pid, int tid, String value) {}
=======
/*
 * SPDX-FileCopyrightText: 2025 The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package com.oplus.uifirst;

public class OplusUIFirstManager {
    private static OplusUIFirstManager sInstance = null;

    public static OplusUIFirstManager getInstance() {
        if (sInstance == null) {
            sInstance = new OplusUIFirstManager();
        }
        return sInstance;
    }

    public void setBinderThreadUxFlag(int pid, int flag) {}
>>>>>>> caab579 (oplus-fwk: Add OsenseResClient and OplusUIFirstManager stub implementation)
}
