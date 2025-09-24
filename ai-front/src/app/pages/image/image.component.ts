import { Component } from '@angular/core';
import { SharedModule } from '../../utils/shared.component';
import { ApiService } from '../../services/api.service';
import { error } from 'console';

@Component({
  selector: 'app-image',
  imports: [SharedModule],
  templateUrl: './image.component.html',
  styleUrl: './image.component.css'
})
export class ImageComponent {


   inputTextPrompt='';
    messagesArray:string[] =[];
   loadingChat=false

   constructor(private apiService:ApiService){}

    askButtonClicked(){
      if(this.inputTextPrompt.trim()==''){
        return
      }

      this.loadingChat=true
      this.apiService.getImageResponse(this.inputTextPrompt).subscribe({
        next:(response)=>{
          this.messagesArray.push(...response)
          console.log(this.messagesArray);
          this.loadingChat=false;
          this.inputTextPrompt='';
        },
        error:(error)=>{
          this.loadingChat=false;
          console.log(error)
        }
      })
    }
}
