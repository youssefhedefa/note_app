package com.example.note_app.features.splash.presentation.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.note_app.R
import com.example.note_app.core.navigation.Routes
import com.example.note_app.features.splash.data.dto.SplashScreenDto
import kotlinx.coroutines.launch

@Composable
fun SplashScreen(modifier: Modifier,navController: NavController){
    val pagerState = rememberPagerState(pageCount = { 2 })

    val scope = rememberCoroutineScope()
    val  splashScreens = listOf(
        SplashScreenDto(
            title = "All Your Thoughts.\nOne Place.",
            subtitle = "Capture your ideas, organize your thoughts, and keep everything in one place.",
            imagePath = painterResource(R.drawable.splash_one),
            imageContentDescription = "Organize all your thoughts"
        ),
        SplashScreenDto(
            title = "Stay Organized.\nNever Forget.",
            subtitle = "Create notes, manage daily tasks, and set reminders to stay on top of everything.",
            imagePath = painterResource(R.drawable.splash_two),
            imageContentDescription = "Manage notes and daily tasks"
        ),
    )

    val isLastSplash = pagerState.currentPage == pagerState.pageCount - 1
    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) {  innerPadding ->
        Column(
            modifier = Modifier.padding(innerPadding),
        ) {
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                SplashScreenItem(
                    modifier = Modifier.fillMaxSize(),
                    splashScreenData = splashScreens[page]
                )
            }

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                contentAlignment = Alignment.Center
            ) {
                SplashNavigationButton(
                    isLastSplash = isLastSplash,
                    onClick = {
                        if (isLastSplash) {
                            navController.navigate(Routes.HOME) {
                                popUpTo(0) {
                                    inclusive = true
                                }
                            }
                        } else {
                            scope.launch {
                                pagerState.animateScrollToPage(
                                    pagerState.currentPage + 1
                                )
                            }
                        }
                    }
                )
            }
        }
    }
}


@Composable
fun SplashNavigationButton(
    isLastSplash: Boolean,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier.size(60.dp),
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Black
        ),
        contentPadding = PaddingValues(0.dp)
    ) {
        Icon(
            painter = painterResource(
                id = if (isLastSplash)
                    R.drawable.outline_check_small_24
                else
                    R.drawable.baseline_arrow_forward_ios_24
            ),
            contentDescription = if (isLastSplash) "Get started" else "Next",
            tint = Color.White,
            modifier = Modifier.size(24.dp)
        )
    }
}

@Composable
fun SplashScreenItem(
    modifier: Modifier = Modifier,
    splashScreenData: SplashScreenDto
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(
                vertical = 42.dp,
                horizontal = 20.dp
            )
    ) {
        Image(
            painter = splashScreenData.imagePath,
            contentDescription = splashScreenData.imageContentDescription,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.5f)
                .padding(bottom = 32.dp, top = 40.dp)
        )

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = splashScreenData.title,
            fontWeight = FontWeight.Bold,
            fontSize = 48.sp,
            lineHeight = 46.sp,
            modifier = Modifier.padding(bottom = 18.dp)
        )

        Text(
            text = splashScreenData.subtitle,
            fontSize = 16.sp,
            modifier = Modifier.padding(bottom = 18.dp)
        )
    }
}