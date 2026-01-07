package com.example.quotes

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.quotes.ui.theme.colormodelmessage
import com.example.quotes.ui.theme.colorusermessage

@Composable
fun chatbot (modifier: Modifier = Modifier , chatbotviewmodel: chatbotviewmodel){
    Column(modifier = Modifier) {
        chatheader()
        messagelist(modifier = Modifier.weight(1f), messagelist = chatbotviewmodel.messagelist)
        messagebox(onmessagesend = {
            chatbotviewmodel.sendmessage(it)
        }
        )
    }
}

@Composable
fun messagelist (modifier: Modifier = Modifier , messagelist : List<Messagemodel>){
    LazyColumn(modifier = modifier, reverseLayout = true) {
        items (messagelist.reversed()){
            Messagerow(messagemodel = it)

        }
    }


}
@Composable
fun Messagerow (messagemodel: Messagemodel) {
    val ismodel = messagemodel.role == "model"
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier.align(
                    if (ismodel) Alignment.BottomStart
                    else Alignment.BottomEnd
                ).padding(
                    start = if (ismodel) 8.dp else 70.dp,
                    end = if (ismodel) 70.dp else 8.dp,
                    top = 8.dp,
                    bottom = 8.dp
                ).clip(RoundedCornerShape(48f))
                    .background(if (ismodel) colormodelmessage else colorusermessage)
                    .padding(16.dp)


            ) {
                Text(text = messagemodel.message, fontWeight = FontWeight.W500, color = Color.White )
            }

        }

    }
}
@Composable
fun chatheader(){
    Box(modifier = Modifier.fillMaxWidth().
    background(MaterialTheme.colorScheme.primary)
        .statusBarsPadding())
    {
        Text(modifier = Modifier.padding(16.dp) ,
            text = "Prompt Flow",
            color = Color.White,
            fontSize =  22.sp
        )
    }
}

@Composable
fun messagebox (onmessagesend : (String) -> Unit){
    var message by remember { mutableStateOf("") }


    Row(modifier = Modifier.fillMaxWidth().padding(2.dp)) {
        OutlinedTextField(
            modifier = Modifier.weight(1F) ,
            value = message,
            onValueChange = { message=it}
        )
        IconButton(onClick = {
            onmessagesend(message)
            message = "" })
        {
            Icon(
            imageVector = Icons.AutoMirrored.Filled.Send,
            contentDescription = "Send"
        ) }
    }
}