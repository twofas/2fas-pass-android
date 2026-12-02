/*
 * SPDX-License-Identifier: BUSL-1.1
 *
 * Copyright © 2026 Two Factor Authentication Service, Inc.
 * Licensed under the Business Source License 1.1
 * See LICENSE file for full terms
 */

package com.twofasapp.core.design.foundation.layout

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.twofasapp.core.design.MdtTheme
import com.twofasapp.core.design.foundation.button.Button
import com.twofasapp.core.design.foundation.other.Space
import com.twofasapp.core.design.foundation.preview.PreviewTheme

@Composable
fun ScrollableCtaColumn(
    modifier: Modifier = Modifier,
    scrollState: ScrollState = rememberScrollState(),
    horizontalAlignment: Alignment.Horizontal = Alignment.Start,
    ctaBackground: Color = MdtTheme.color.background,
    ctaTopSpacing: Dp = 8.dp,
    cta: @Composable ColumnScope.() -> Unit,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(modifier = modifier) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(scrollState)
                    .heightIn(min = maxHeight),
                horizontalAlignment = horizontalAlignment,
                content = content,
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(ctaBackground)
                .padding(top = ctaTopSpacing),
            horizontalAlignment = horizontalAlignment,
            content = cta,
        )
    }
}

@Preview
@Composable
private fun Preview() {
    PreviewTheme {
        ScrollableCtaColumn(
            modifier = Modifier.fillMaxSize(),
            cta = {
                Button(
                    text = "Continue",
                    modifier = Modifier.fillMaxWidth(),
                )
            },
        ) {
            Text(text = "Header")
            Space(1f)
            Text(text = "Bottom content")
        }
    }
}