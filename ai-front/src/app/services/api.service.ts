import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { CricketResponse } from '../models/cricket.response';

@Injectable({
  providedIn: 'root'
})
export class ApiService {

  constructor(private http:HttpClient) { }

  baseUrl='http://localhost:8181/api/v1';
  // now perfect to call api to get random value

  getRandomResponse(prompt:string):Observable <string>{
    return this.http.get(`${this.baseUrl}/chat?inputText=${prompt}`,{responseType:'text'});
  }
  getCricketResponse(cricketPrompt:string):Observable <CricketResponse>{
    return this.http.get<CricketResponse>(`${this.baseUrl}/chat/cricket?inputText=${cricketPrompt}`)
  }

  getImageResponse(imageDescription :string):Observable<string[]>{
return this.http.get<string[]>(`${this.baseUrl}/chat/images?imageDescription=${imageDescription}`)
  }
}
