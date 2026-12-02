/*
 * SPDX-License-Identifier: BUSL-1.1
 *
 * Copyright © 2025 Two Factor Authentication Service, Inc.
 * Licensed under the Business Source License 1.1
 * See LICENSE file for full terms
 */

package com.twofasapp.feature.importvault.ui.states

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.twofasapp.core.design.MdtIcons
import com.twofasapp.core.design.MdtTheme
import com.twofasapp.core.design.feature.headers.ScreenHeader
import com.twofasapp.core.design.foundation.button.Button
import com.twofasapp.core.design.foundation.layout.ScrollableCtaColumn
import com.twofasapp.core.design.foundation.preview.PreviewTheme
import com.twofasapp.core.locale.MdtLocale

@Composable
fun ErrorState(
    title: String,
    text: String,
    onCtaClick: () -> Unit = {},
) {
    ScrollableCtaColumn(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        cta = {
            Button(
                text = MdtLocale.strings.commonTryAgain,
                modifier = Modifier.fillMaxWidth(),
                onClick = onCtaClick,
            )
        },
    ) {
        ScreenHeader(
            title = title,
            description = text,
            icon = MdtIcons.Error,
            iconTint = MdtTheme.color.primary,
        )
    }
}

@Preview
@Composable
private fun Preview() {
    PreviewTheme {
        ErrorState(
            title = MdtLocale.strings.commonError,
            text = MdtLocale.strings.importVaultErrorCorruptFile,
        )
    }
}