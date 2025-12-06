import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.astraai.ChatViewmodel
import com.example.astraai.Messagemodel
import com.example.astraai.R
import com.example.astraai.ui.theme.Purple80

@Composable
fun Chatpage(modifier: Modifier = Modifier, chatviewmodel: ChatViewmodel) {


    Column(
        modifier = modifier .background(color = Color(0xFFEFFAFA)) ,


    ) {

        Header()

        Responsetext(modifier = modifier
            .weight(1f)



            ,  chatviewmodel.msglist)

        MessageInput(onmessagesent = {
            chatviewmodel.sendMessage(it)
        })




    }


}

@Composable
fun Header() {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(7.dp)
            .background(color = Color(0xFF800785) ,  shape = RoundedCornerShape(10.dp))


    ){
        Text(
            "Astra AI" , Modifier.padding(16.dp) ,
              color = Color.White ,
              fontSize = 22.sp


        )

    }

}


@Composable
fun MessageInput(onmessagesent : (String)-> Unit ) {

    var message by remember {      mutableStateOf(" ")      }

    Row(
        modifier = Modifier.padding(8.dp) ,
        verticalAlignment = Alignment.CenterVertically ,

        ) {

        OutlinedTextField(
            modifier = Modifier.weight(1f) ,
            value =  message,
            onValueChange = {
                message =it
            }  ,
            placeholder = {
                Text("Type your message here" ,  color = Color.Blue)
            }
        )

        IconButton(onClick = {
//            if (message.isEmpty()){
//                onmessagesent(message)
//                message = " "
//            }
            onmessagesent(message)
            message = " "

        }
            )

        {


            Icon(Icons.Default.Send  , contentDescription = "send" ,
                modifier = Modifier.size(30.dp)
            )



        }

    }


}

@Composable
fun Responsetext(modifier: Modifier = Modifier , res_list : List<Messagemodel>) {

            if (res_list.isEmpty()){

                Column (

                    modifier.fillMaxWidth().padding(vertical = 190.dp , horizontal = 0.dp) ,
                        //.border(  width = 1.dp,  color = Color.Black , shape = RoundedCornerShape(10.dp)
                    horizontalAlignment = Alignment.CenterHorizontally ,
                    verticalArrangement = Arrangement.Center



                ){
                    Icon(painter = painterResource(R.drawable.outline_add_comment_24) ,
                        contentDescription = "no message" ,
                        modifier.size(70.dp) ,
                                tint = Purple80

                    )
                     Text("Ask Me Anything...." ,  fontSize = 20.sp)
                }

            } else {

                LazyColumn(
                    modifier = modifier  ,
                    reverseLayout = true

                ) {

                    items(res_list.reversed())   {

                        Messagerow(messagemodle = it)

                    }
                }
            }



}

@Composable
fun Messagerow(messagemodle : Messagemodel) {

    val isModel = messagemodle.role=="model"

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(modifier = Modifier.fillMaxWidth()){

            Box(
                modifier = Modifier.align(
                    if (isModel) Alignment.BottomStart else Alignment.BottomEnd

                )
                    .padding(
                        start = if(isModel) 8.dp  else  70.dp ,
                        end =  if(isModel) 70.dp else 8.dp ,
                        top = 8.dp ,
                        bottom = 8.dp
                    )

                    .clip(RoundedCornerShape(48f))
                    .background(if (isModel) Color(0xFFF7F7FC) else Color(0xFFF7F7FC))
                    .border(width = 1.dp , color = Color.Black , shape = RoundedCornerShape(48f) )
                    .padding(16.dp)
            ){
SelectionContainer() {
    Text(text = messagemodle.respns , fontWeight = FontWeight.W500 ,  color = Color.Black)

}



            }


        }

    }

}