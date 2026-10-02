package com.desiredpc

import android.app.Activity
import android.app.admin.DevicePolicyManager
import android.content.Intent
import android.os.Bundle

class ProvisioningActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        when (intent.action) {

            DevicePolicyManager.ACTION_GET_PROVISIONING_MODE -> {
                handleGetProvisioningMode()
            }

            DevicePolicyManager.ACTION_ADMIN_POLICY_COMPLIANCE -> {
                handleAdminPolicyCompliance()
            }

            else -> {
                setResult(RESULT_CANCELED)
                finish()
            }
        }
    }

    private fun handleGetProvisioningMode() {

        val allowedModes =
            intent.getIntegerArrayListExtra(
                DevicePolicyManager.EXTRA_PROVISIONING_ALLOWED_PROVISIONING_MODES
            )

        if (
            allowedModes != null &&
            !allowedModes.contains(
                DevicePolicyManager.PROVISIONING_MODE_FULLY_MANAGED_DEVICE
            )
        ) {
            setResult(RESULT_CANCELED)
            finish()
            return
        }

        val resultIntent = Intent().apply {

            putExtra(
                DevicePolicyManager.EXTRA_PROVISIONING_MODE,
                DevicePolicyManager.PROVISIONING_MODE_FULLY_MANAGED_DEVICE
            )

            putExtra(
                DevicePolicyManager.EXTRA_PROVISIONING_SKIP_EDUCATION_SCREENS,
                true
            )
        }

        setResult(RESULT_OK, resultIntent)
        finish()
    }

    private fun handleAdminPolicyCompliance() {

        // 後ほどここに
        // APN設定
        // 必要アプリの設定
        // その他のDevice Owner設定
        // を追加する

        setResult(RESULT_OK)
        finish()
    }
}