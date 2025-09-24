import { Component } from '@angular/core';
import { SharedModule } from '../../utils/shared.component';
import { Message } from '../../models/message';
import { ApiService } from '../../services/api.service';

@Component({
  selector: 'app-cricket',
  imports: [SharedModule],
  templateUrl: './cricket.component.html',
  styleUrl: './cricket.component.css'
})
export class CricketComponent {

   inputTextPrompt='';
    messagesArray:Message[] =[];
    loadingChat=false


    constructor(private apiService:ApiService){ }
    
    askButtonClicked(){

      if(this.inputTextPrompt.trim()==''){
        return;
      }

      this.messagesArray.push(new Message(this.inputTextPrompt,true))
    this.loadingChat=true
    this.apiService.getCricketResponse(this.inputTextPrompt).subscribe({
      next:(data)=>{

       const msg= new Message(data.content,false);
        this.messagesArray.push(msg);
        this.loadingChat=false;
        this.inputTextPrompt='';

      },
      error:(error)=>{
        console.log(error);
        this.loadingChat=false;

      }
    })
    }
}
