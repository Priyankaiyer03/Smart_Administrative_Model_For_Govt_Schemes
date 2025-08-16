import { Component, OnInit } from '@angular/core';
import { SchemeService } from '../scheme.service';
@Component({
  selector: 'app-memberdashboard',
  templateUrl: './memberdashboard.component.html',
  styleUrls: ['./memberdashboard.component.css']
})
export class MemberdashboardComponent implements OnInit {

  model:any={};
  memberlist:any={};
  list:any=[];
  membername:string="";
  memberid = sessionStorage.getItem('userid')
  constructor(private service:SchemeService) { }

  ngOnInit(): void {
    const memberid = sessionStorage.getItem('userid')
    this.service.GetMemberbyId(memberid)
    .subscribe({
      next:(data)=>
      {
        this.memberlist=data;
        this.membername = data.name
      }
    })
  }

}
