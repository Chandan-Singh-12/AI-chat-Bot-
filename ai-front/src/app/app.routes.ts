
import { Routes } from '@angular/router';
import { ChatComponent } from './pages/chat/chat.component';
import { CricketComponent } from './pages/cricket/cricket.component';
import { ImageComponent } from './pages/image/image.component';
import { DashboardComponent } from './pages/dashboard/dashboard.component';



export const routes: Routes = [
    {
        path:'',
        redirectTo:'dashboard',
        pathMatch:'full',
    }
    ,
    
    {
    path:'chat',
    component:ChatComponent,
    }
    ,
    {
        path:'cricket',
        component:CricketComponent,
    },
    {
        path:'image',
        component:ImageComponent,
    },
    {
        path:'dashboard',
        component:DashboardComponent,
    }
   
];
