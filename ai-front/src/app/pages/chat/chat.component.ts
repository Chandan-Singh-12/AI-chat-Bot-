import { Component } from '@angular/core';
import { SharedModule } from '../../utils/shared.component';
import { ApiService } from '../../services/api.service';
import { response } from 'express';
import { Message } from '../../models/message';

@Component(
  {
    selector: 'app-chat',
    imports: [SharedModule],
    templateUrl: './chat.component.html',
    styleUrl: './chat.component.css'
  })
export class ChatComponent {

  constructor(private apiService: ApiService) { }

  inputTextPrompt = '';
  messagesArray: Message[] = [];
  loadingChat = false


  askButtonClicked() {

    if (this.inputTextPrompt.trim() == '') {
      return
    }

    this.messagesArray.push(new Message(this.inputTextPrompt, true));
    this.loadingChat = true
    this.apiService.getRandomResponse(this.inputTextPrompt)
      .subscribe({
        next: (response) => {
          console.log(response);
          this.messagesArray.push(new Message(response, false));
          this.inputTextPrompt = ''
          this.loadingChat = false
        },
        error: (error) => {
          console.log(error)
          this.loadingChat = false
        }
      })
  }
}
