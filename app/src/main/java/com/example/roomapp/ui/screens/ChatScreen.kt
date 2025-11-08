package com.example.roomapp.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.roomapp.data.remote.model.ChatModel
import com.example.roomapp.viewModel.ChatViewModel

@Composable
fun ChatScreen(
    viewModel: ChatViewModel = hiltViewModel()
) {

    val messages by remember {
        derivedStateOf {
            viewModel.message.reversed()
        }
    }

    val isTyping = viewModel.isTyping

    val isLoaded = viewModel.isLoaded

    var userInput by remember {
        mutableStateOf(
            ""
        )
    }

    val listSate = rememberLazyListState(
        initialFirstVisibleItemIndex = if (messages.isEmpty()) 0 else messages.size - 1
    )
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listSate.animateScrollToItem(messages.size - 1, scrollOffset = 0)
        }
    }


    if (!isLoaded.value) {
        Box(
            Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
    } else {
        Scaffold { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                LazyColumn(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.Bottom,
                    contentPadding = PaddingValues(vertical = 8.dp),
                    state = listSate
                ) {
                    items(messages.reversed()) { message ->
                        AnimatedMessage(message)
                    }
                    if (isTyping) {
                        item {
                            TypingBox()
                        }
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 10.dp)
                            .background(Color.Transparent),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        TextField(
                            value = userInput,
                            onValueChange = {
                                userInput = it
                            },
                            modifier = Modifier
                                .weight(1f)
                                .clip(
                                    RoundedCornerShape(24.dp)
                                ),
                            placeholder = {
                                Text(
                                    text = "پیام خود را بنویسید",
                                    fontSize = 14.sp,
                                    maxLines = 1
                                )
                            },
                            textStyle = LocalTextStyle.current.copy(textAlign = TextAlign.Right),
                            colors = TextFieldDefaults.colors(
                                focusedIndicatorColor = Color.Transparent,
                                unfocusedIndicatorColor = Color.Transparent,
                                disabledIndicatorColor = Color.Transparent,
                                cursorColor = MaterialTheme.colorScheme.primary,
                                disabledTextColor = LocalContentColor.current,
                                disabledPlaceholderColor = LocalContentColor.current.copy(alpha = 0.5f),
                                disabledContainerColor = MaterialTheme.colorScheme.surface,
                                focusedContainerColor = Color.LightGray.copy(.5f),
                                unfocusedContainerColor = Color.LightGray.copy(.5f)
                            ),
                            maxLines = 4,
                            enabled = !isTyping,
                            singleLine = true,
                            leadingIcon = {
                                IconButton(
                                    onClick = {
                                        viewModel.sendMessage(userInput)
                                        userInput = ""
                                    },
                                    enabled = !isTyping && userInput.isNotBlank(),
                                    shape = RoundedCornerShape(18.dp),
                                    colors = IconButtonDefaults.iconButtonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        disabledContainerColor = MaterialTheme.colorScheme.primary.copy(
                                            0.3f
                                        ),
                                        contentColor = Color.White,
                                        disabledContentColor = Color.White
                                    ),
                                    modifier = Modifier
                                        .width(70.dp)
                                        .padding(horizontal = 8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.Send,
                                        contentDescription = "send text",
                                        modifier = Modifier.rotate(180f)
                                    )
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AnimatedMessage(message: ChatModel) {
    val visibleState = remember {
        MutableTransitionState(false)
            .apply {
                targetState = true
            }
    }
    AnimatedVisibility(
        visibleState = visibleState,
        enter = fadeIn(tween(400)) + slideInVertically(tween(400)) { it / 2 },
        exit = fadeOut(tween(300)) + slideOutVertically(tween(300))
    ) {
        ChatBox(message.message, message.isUserMessage)
    }
}

@Composable
fun ChatBox(message: String, isFromUser: Boolean) {

    val backgroundColor = if (isFromUser) {
        MaterialTheme.colorScheme.primary.copy(.85f)
    } else {
        MaterialTheme.colorScheme.surface
    }
    val textColor =
        if (isFromUser) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface

    val chatBoxShape = if (isFromUser) {
        RoundedCornerShape(
            topStart = 16.dp,
            bottomStart = 16.dp,
            topEnd = 16.dp
        )
    } else {
        RoundedCornerShape(
            topEnd = 16.dp,
            topStart = 16.dp,
            bottomEnd = 16.dp
        )
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isFromUser) Arrangement.End else Arrangement.Start
    ) {
        Box(
            modifier = Modifier
                .padding(6.dp)
                .shadow(4.dp, chatBoxShape)
                .background(backgroundColor, shape = chatBoxShape)
                .padding(vertical = 10.dp, horizontal = 16.dp)
        ) {
            Text(
                text = message,
                fontSize = 16.sp,
                color = textColor
            )
        }
    }
}

@Composable
fun TypingBox() {
    val infiniteTransition = rememberInfiniteTransition()
    val dots by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(
            tween(
                durationMillis = 1500,
                easing = LinearEasing
            )
        )
    )
    val dotCount = dots.toInt() % 5

    Row(
        modifier = Modifier
            .padding(6.dp)
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 20.dp, vertical = 12.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            "هوش مصنوعی درحال نوشتن است",
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.width(8.dp))

        repeat(dotCount) {
            Box(
                modifier = Modifier
                    .size(6.dp)
                    .background(
                        color = MaterialTheme.colorScheme.primary,
                        shape = CircleShape
                    )
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
    }

}