package com.flaao0.vknewsclient.ui.theme

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.MoreVert
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.flaao0.vknewsclient.R


@Composable
fun PostCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 8.dp, bottom = 8.dp)
    ) {

        Column(
        ) {
            PostHeader()

            Text(
                modifier = Modifier.padding(top = 12.dp, start = 8.dp, end = 8.dp),
                text = LoremIpsum(7).values.toList().first(),
                fontSize = 16.sp,
                fontWeight = FontWeight.W400,
                color = MaterialTheme.colorScheme.onPrimary
            )

            Image(
                painter = painterResource(R.mipmap.post_image),
                contentDescription = "",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                contentScale = ContentScale.FillWidth
            )

            PostBottom()
        }
    }
}

@Composable
private fun PostHeader() {
    Row(
        verticalAlignment = Alignment.CenterVertically, modifier = Modifier.fillMaxWidth().padding(start = 8.dp, end = 8.dp)
    ) {
        Image(
            painter = painterResource(R.drawable.ic_avatar),
            contentDescription = "user_avatar",
            modifier = Modifier
                .clip(shape = CircleShape)
                .size(40.dp)
        )
        Column(
            modifier = Modifier
                .padding(start = 16.dp)
                .weight(1f), Arrangement.Center
        ) {
            Text(
                text = "user_name",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }

        Icon(
            imageVector = Icons.Rounded.MoreVert,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSecondary
        )
    }
}

@Composable
private fun PostBottom() {
    Row(
        modifier = Modifier.padding(top = 6.dp, start = 8.dp, end = 8.dp)
    ) {
        IconsBottom(R.drawable.heart_svgrepo_com, 52)
        IconsBottom(R.drawable.ic_message, 32)
        IconsBottom(R.drawable.ic_share, 121)
        Spacer(Modifier.weight(1f))

        Text(
            text = "00:00",
            color = MaterialTheme.colorScheme.onSecondary,
            fontSize = 16.sp,
            textAlign = TextAlign.End,
            modifier = Modifier.padding(end = 4.dp)
        )
    }
}

@Composable
private fun IconsBottom(imageId: Int, value: Int) {
    Image(
        painter = painterResource(imageId),
        contentDescription = "like",
        modifier = Modifier.size(25.dp),
        colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.onPrimary)
    )
    Text(
        text = value.toString(),
        color = MaterialTheme.colorScheme.onPrimary,
        fontSize = 14.sp,
        modifier = Modifier.padding(start = 6.dp, end = 14.dp)
    )
}

@Preview
@Composable
fun PreviewPostCardLight() {
    VkNewsClientTheme(darkTheme = false) {
        PostCard()
    }
}

@Preview
@Composable
fun PreviewPostCardNight() {
    VkNewsClientTheme(darkTheme = true) {
        Box(modifier = Modifier.background(MaterialTheme.colorScheme.primary)) {
            PostCard()
        }
    }
}