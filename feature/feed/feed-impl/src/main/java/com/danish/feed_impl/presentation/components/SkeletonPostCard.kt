package com.danish.feed_impl.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.danish.designsystem.components.ShimmerEffect
import com.danish.designsystem.theme.AppTheme
@Composable
fun SkeletonPostCard() {
    val colors = AppTheme.colors

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = colors.surface,
                shape = RoundedCornerShape(16.dp)
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 14.dp, top = 14.dp, end = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ShimmerEffect(
                modifier = Modifier.size(44.dp),
                height = 44.dp,
                shape = CircleShape
            )

            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(top = 3.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ShimmerEffect(
                    modifier = Modifier.fillMaxWidth(0.55f),
                    height = 13.dp
                )

                ShimmerEffect(
                    modifier = Modifier.fillMaxWidth(0.35f),
                    height = 10.dp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Column(
            modifier = Modifier.padding(horizontal = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            ShimmerEffect(
                modifier = Modifier.fillMaxWidth(0.75f),
                height = 16.dp
            )

            ShimmerEffect(
                modifier = Modifier.fillMaxWidth(),
                height = 12.dp
            )

            ShimmerEffect(
                modifier = Modifier.fillMaxWidth(0.9f),
                height = 12.dp
            )

            ShimmerEffect(
                modifier = Modifier.fillMaxWidth(0.5f),
                height = 12.dp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 14.dp, end = 14.dp, bottom = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            repeat(3) {
                ShimmerEffect(
                    modifier = Modifier.width(44.dp),
                    height = 12.dp
                )
            }
        }
    }
}