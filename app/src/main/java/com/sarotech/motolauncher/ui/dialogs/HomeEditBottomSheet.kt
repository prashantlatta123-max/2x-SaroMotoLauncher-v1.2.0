package com.sarotech.motolauncher.ui.dialogs

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.widget.Toast
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.sarotech.motolauncher.R
import com.sarotech.motolauncher.ui.SettingsActivity
import com.sarotech.motolauncher.ui.SettingsSubActivity

object HomeEditBottomSheet {

    fun show(context: Context) {
        val view = LayoutInflater.from(context).inflate(R.layout.dialog_home_edit, null)
        val dialog = BottomSheetDialog(context)
        dialog.setContentView(view)

        view.findViewById<View>(R.id.btnEditWallpaper).setOnClickListener {
            dialog.dismiss()
            try {
                context.startActivity(Intent(Intent.ACTION_SET_WALLPAPER))
            } catch (_: Exception) {
                Toast.makeText(context, "No wallpaper picker found", Toast.LENGTH_SHORT).show()
            }
        }
        view.findViewById<View>(R.id.btnEditGradient).setOnClickListener {
            dialog.dismiss()
            GradientWallpaperDialog.show(context)
        }
        view.findViewById<View>(R.id.btnEditIcons).setOnClickListener {
            dialog.dismiss()
            openSub(context, "ICONS", "Icons & Labels")
        }
        view.findViewById<View>(R.id.btnEditHomeGrid).setOnClickListener {
            dialog.dismiss()
            openSub(context, "HOME", "Home Screen")
        }
        view.findViewById<View>(R.id.btnEditDrawer).setOnClickListener {
            dialog.dismiss()
            openSub(context, "DRAWER", "App Drawer")
        }
        view.findViewById<View>(R.id.btnEditAllSettings).setOnClickListener {
            dialog.dismiss()
            context.startActivity(Intent(context, SettingsActivity::class.java))
        }

        dialog.show()
    }

    private fun openSub(context: Context, section: String, title: String) {
        context.startActivity(
            Intent(context, SettingsSubActivity::class.java)
                .putExtra(SettingsSubActivity.EXTRA_SECTION, section)
                .putExtra(SettingsSubActivity.EXTRA_TITLE, title)
        )
    }
}
