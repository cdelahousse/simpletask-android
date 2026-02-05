/**
 * This file is part of Simpletask.

 * Copyright (c) 2009-2012 Todo.txt contributors (http://todotxt.com)
 * Copyright (c) 2013- Mark Janssen

 * LICENSE:

 * Todo.txt Touch is free software: you can redistribute it and/or modify it under the terms of the GNU General Public
 * License as published by the Free Software Foundation, either version 2 of the License, or (at your option) any
 * later version.

 * Todo.txt Touch is distributed in the hope that it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 * warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the GNU General Public License for more
 * details.

 * You should have received a copy of the GNU General Public License along with Todo.txt Touch.  If not, see
 * //www.gnu.org/licenses/>.

 * @author Mark Janssen
 * *
 * @license http://www.gnu.org/licenses/gpl.html
 * *
 * @copyright 2009-2012 Todo.txt contributors (http://todotxt.com)
 * *
 * @copyright 2013- Mark Janssen
 */
package nl.mpcjanssen.simpletask

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.core.content.pm.ShortcutInfoCompat
import androidx.core.content.pm.ShortcutManagerCompat
import androidx.core.graphics.drawable.IconCompat

class AddTaskShortcut : ThemedNoActionBarActivity() {

    public override fun onCreate(savedInstanceState: Bundle?) {
        Log.d(TAG, "onCreate()")
        super.onCreate(savedInstanceState)
        setupShortcut()
        finish()
    }

    private fun setupShortcut() {
        val shortcutIntent = Intent(Intent.ACTION_MAIN)
        shortcutIntent.setClassName(this, AddTask::class.java.name)

        // Launchers ignore the legacy EXTRA_SHORTCUT_* result for apps targeting Android 8+
        val shortcutInfo = ShortcutInfoCompat.Builder(this, "add_task_shortcut")
                .setShortLabel(getString(R.string.shortcut_addtask_name))
                .setIcon(IconCompat.createWithResource(this, R.drawable.ic_launcher))
                .setIntent(shortcutIntent)
                .build()

        val intent = ShortcutManagerCompat.createShortcutResultIntent(this, shortcutInfo)
        setResult(Activity.RESULT_OK, intent)
    }

    companion object {
        private val TAG = AddTaskShortcut::class.java.simpleName
    }
}
