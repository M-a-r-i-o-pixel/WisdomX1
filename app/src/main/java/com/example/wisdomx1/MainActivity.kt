package com.example.wisdomx1

import android.graphics.fonts.FontStyle
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.wisdomx1.ui.theme.WisdomX1Theme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WisdomX1Theme {
                Application()
            }
        }
    }
}

@Composable

fun ShowList(modifier: Modifier=Modifier) {
    LazyColumn(
        modifier=modifier.fillMaxSize().background(Color.Cyan),
        horizontalAlignment=Alignment.CenterHorizontally,
        verticalArrangement=Arrangement.Center
    ) {
        item{
            Card(
                modifier=modifier.fillMaxWidth().padding(16.dp)
            ){
                Column(modifier=modifier.background(Color.Red).fillMaxWidth().padding(16.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
                    Image(
                        painter=painterResource(R.drawable.banana),
                        contentDescription="banana art",
                        modifier=modifier.width(300.dp).height(300.dp)
                    )
                    Spacer(modifier=modifier.height(10.dp))
                    Text(
                        text="\"If she does not have apples than she is not Ana.\nIf she has apples than she may be Ana.\nIf she is Ana than she must have apples\n\nOne thing is for sure :\n Ana's a Banana!\"",
                        modifier=modifier,
                        textAlign=TextAlign.Center,
                        fontSize=20.sp,
                        fontWeight= FontWeight.Bold,
                        lineHeight=30.sp,
                        color=Color.Black
                    )
                }
            }
        }

        item{
            Card(
                modifier=modifier.fillMaxWidth().padding(16.dp)
            ){
                Column(modifier=modifier.background(Color.Black).fillMaxWidth().padding(16.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
                    Image(
                        painter=painterResource(R.drawable.sunset),
                        contentDescription="sunset",
                        modifier=modifier.width(300.dp).height(300.dp)
                    )
                    Spacer(modifier=modifier.height(10.dp))
                    Text(
                        text="To live is to die. Did you ever saw a dead man dying?",
                        modifier=modifier,
                        textAlign=TextAlign.Center,
                        fontSize=20.sp,
                        lineHeight=30.sp,
                        fontWeight=FontWeight.Bold,
                        color=Color.White
                    )
                }
            }
        }


        item{
            Card(
                modifier=modifier.fillMaxWidth().padding(16.dp)
            ){
                Column(modifier=modifier.background(Color.Blue).fillMaxWidth().padding(16.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
                    Image(
                        painter=painterResource(R.drawable.sky1),
                        contentDescription="blue",
                        modifier=modifier.width(300.dp).height(300.dp)
                    )
                    Spacer(modifier=modifier.height(10.dp))
                    Text(
                        text="Blue is deep. I love blue.",
                        modifier=modifier,
                        textAlign=TextAlign.Center,
                        fontSize=20.sp,
                        lineHeight=30.sp,
                        fontWeight=FontWeight.Bold,
                        color=Color.Yellow
                    )
                }
            }
        }

        item{
            Card(
                modifier=modifier.fillMaxWidth().padding(16.dp)
            ){
                Column(modifier=modifier.background(Color.White).fillMaxWidth().padding(16.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
                    Image(
                        painter=painterResource(R.drawable.greysky),
                        contentDescription="grey",
                        modifier=modifier.width(300.dp).height(300.dp)
                    )
                    Spacer(modifier=modifier.height(10.dp))
                    Text(
                        text="Nothing compares with hope lost in the storm... When I die I want a storm.\nI don't know why this is beautiful (for me)",
                        modifier=modifier,
                        textAlign=TextAlign.Center,
                        fontSize=20.sp,
                        lineHeight=30.sp,
                        fontWeight=FontWeight.Bold,
                        color=Color.Red
                    )
                }
            }
        }

        item{
            Card(
                modifier=modifier.fillMaxWidth().padding(16.dp)
            ){
                Column(modifier=modifier.background(Color.Green).fillMaxWidth().padding(16.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
                    Image(
                        painter=painterResource(R.drawable.evilspongebob1),
                        contentDescription="spongebob",
                        modifier=modifier.width(300.dp).height(300.dp)
                    )
                    Spacer(modifier=modifier.height(10.dp))
                    Text(
                        text="When pants are squared , \n the sun shines bright.",
                        modifier=modifier,
                        textAlign=TextAlign.Center,
                        fontSize=20.sp,
                        lineHeight=30.sp,
                        fontWeight=FontWeight.Bold,
                        color=Color.Blue
                    )
                }
            }
        }


        item{
            Card(
                modifier=modifier.fillMaxWidth().padding(16.dp)
            ){
                Column(modifier=modifier.background(Color.Yellow).fillMaxWidth().padding(16.dp),horizontalAlignment=Alignment.CenterHorizontally,verticalArrangement=Arrangement.Center){
                    Image(
                        painter=painterResource(R.drawable.craninum),
                        contentDescription="cranium",
                        modifier=modifier.width(300.dp).height(300.dp)
                    )
                    Spacer(modifier=modifier.height(10.dp))
                    Text(
                        text="Biology, can forget it,\n can't run from it .",
                        modifier=modifier,
                        textAlign=TextAlign.Center,
                        fontSize=20.sp,
                        lineHeight=30.sp,
                        fontWeight=FontWeight.Bold,
                        color=Color.Blue
                    )
                }
            }
        }


    }
}




@Preview
@Composable
fun Application(){
    ShowList()
}