import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { Scheme } from '../scheme';
import { SchemeService } from '../scheme.service';

@Component({
  selector: 'app-viewmembers',
  templateUrl: './viewmembers.component.html',
  styleUrls: ['./viewmembers.component.css'],
})
export class ViewmembersComponent implements OnInit {
  model: any = {};
  memberlist: any = [];
  castelist: any = [];
  hide: boolean = false;
  usertypelist: any = [];

  mstatus: any = [
    { type: 'single' },
    { type: 'married' },
    { type: 'window' },
    { type: 'divorced' },
  ];

  gender: any = [
    { types: 'male' },
    { types: 'female' },
    { types: 'transgender' },
  ];

  constructor(private schemeservice: SchemeService, private router: Router) {}

  ngOnInit(): void {
    this.GetMember();
    this.GetType();
    this.GetCaste();
  }

  GetMember() {
    this.schemeservice.GetMembers().subscribe({
      next: (data) => {
        this.memberlist = data as any[];
      },
    });
  }

  Showdata(mlist: Scheme) {
    debugger;
    this.model = Object.assign({}, mlist);
    this.hide = !this.hide;
  }

  Delete(memberid) {
    if (confirm('Are you sure to delete it?')) {
      this.schemeservice.DeleteMember(memberid).subscribe({
        next: (data) => {
          alert(data)
          this.ClearAll();
          this.GetMember();
        },
        error:(err)=>{
          console.log(err);
          
        }
      });
    }
  }

  ClearAll() {
    this.model.id = '';
    this.model.name = '';
    this.model.userType = '';
    this.model.password = '';
    this.model.aadharNo = '';
    this.model.phone = '';
    this.model.address = '';
    this.model.maritalStatus = '';
    this.model.caste = '';
    this.model.gender = '';
    this.model.address = '';


  }

  GetCaste() {
    this.schemeservice.GetCaste().subscribe({
      next: (data) => {
        this.castelist = data as any[];
      },
    });
  }

  GetType() {
    debugger;
    this.schemeservice.GetUserType().subscribe({
      next: (data) => {
        this.usertypelist = data as any[];
      },
    });
  }

  Edit() {
    debugger;
    this.schemeservice.EditMember(this.model.id,this.model).subscribe({
      next: (data) => {
        alert(data)
        this.hide = false;
        this.ClearAll();
        this.GetMember();
      },
    });
  }
}
