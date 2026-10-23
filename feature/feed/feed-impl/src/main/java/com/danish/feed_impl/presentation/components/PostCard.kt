package com.danish.feed_impl.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.danish.designsystem.components.AppText
import com.danish.designsystem.theme.AppShape
import com.danish.designsystem.theme.AppTextStyle
import com.danish.designsystem.theme.AppTheme
import com.danish.designsystem.utils.formatCount
import com.danish.domain.feed.model.Post

@Composable
fun PostCard(
    post: Post,
    modifier: Modifier = Modifier
) {
    val colors = AppTheme.colors

    Card(
        modifier = modifier.fillMaxWidth(),
        shape = AppShape.Large,
        colors = CardDefaults.cardColors(
            containerColor = colors.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Author header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(AppShape.Circle)
                        .background(colors.primary.copy(alpha = 0.1f)),
                    contentAlignment = Alignment.Center
                ) {
                    AsyncImage(
                        model = post.author?.image,
                        contentDescription = "Profile picture",
                        modifier = Modifier
                            .size(44.dp)
                            .clip(AppShape.Circle),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    AppText(
                        text = post.author?.fullName ?: "Unknown User",
                        style = AppTextStyle.Subtitle
                    )

                    post.author?.username?.let { username ->
                        AppText(
                            text = "@$username",
                            style = AppTextStyle.BodySmall,
                            color = colors.onSurface.copy(alpha = 0.6f)
                        )
                    }
                }

                IconButton(
                    onClick = { /* More options */ },
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.MoreHoriz,
                        contentDescription = "More options",
                        tint = colors.onSurface.copy(alpha = 0.7f),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            // Post content
            Column(
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AppText(
                    text = post.title,
                    style = AppTextStyle.Heading
                )

                AppText(
                    text = post.body,
                    style = AppTextStyle.Body,
                    color = colors.onSurface.copy(alpha = 0.85f)
                )

                if (post.tags.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(2.dp))
                    AppText(
                        text = post.tags.joinToString(" ") { "#$it" },
                        style = AppTextStyle.BodySmall,
                        color = colors.primary
                    )
                }
            }

            // Divider
            HorizontalDivider(
                thickness = 1.dp,
                color = colors.onSurface.copy(alpha = 0.08f)
            )

            // Post stats & actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    // Likes
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.clickable { /* Like click */ }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.FavoriteBorder,
                            contentDescription = "Like",
                            tint = colors.onSurface.copy(alpha = 0.7f),
                            modifier = Modifier.size(20.dp)
                        )
                        AppText(
                            text = post.reactions.likes.toString(),
                            style = AppTextStyle.BodySmall,
                            color = colors.onSurface.copy(alpha = 0.7f)
                        )
                    }
                    // Views
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Visibility,
                            contentDescription = "Views",
                            tint = colors.onSurface.copy(alpha = 0.7f),
                            modifier = Modifier.size(20.dp)
                        )
                        AppText(
                            text = formatCount(post.views),
                            style = AppTextStyle.BodySmall,
                            color = colors.onSurface.copy(alpha = 0.7f)
                        )
                    }
                }

                // Share
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    IconButton(
                        onClick = { /* Share */ },
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Share,
                            contentDescription = "Share",
                            tint = colors.onSurface.copy(alpha = 0.7f),
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }
    }
}
