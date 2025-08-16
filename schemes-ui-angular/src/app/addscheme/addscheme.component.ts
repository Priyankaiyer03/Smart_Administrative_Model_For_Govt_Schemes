import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { observable } from 'rxjs';
import { Scheme } from '../scheme';
import { SchemeService } from '../scheme.service';
import { Ng2SearchPipeModule } from 'ng2-search-filter';
import { NgToastService } from 'ng-angular-popup';

@Component({
  selector: 'app-addscheme',
  templateUrl: './addscheme.component.html',
  styleUrls: ['./addscheme.component.css']
})
export class AddschemeComponent implements OnInit {

  usertypelist: any = [];
  model: any = {};
  flag: boolean = true;
  errormessage: string = "";
  allschemelist: any = [];
  castelist: any = [];
  searchtext: string = "";

  isusertype: boolean = false;
  iscaste: boolean = false;
  ismaritialstatus: boolean = false;
  isschemetitle: boolean = false;
  isschemedesc: boolean = false;
  isage: boolean = false;
  isendge: boolean = false;
  isdocs: boolean = false;
  isgender: boolean = false;
  isshow: boolean = false;
  isstatus: boolean = false;


  mstatus: any = [
    { type: "all" },
    { type: "single" },
    { type: "married" },
    { type: "window" },
    { type: "divorced" },
  ]

  schemestatus: any = [
    { types: "running" },
    { types: "expired" },
  ]

  gender: any = [
    { types: "all" },
    { types: "male" },
    { types: "female" },
    { types: "transgender" },
  ]

  constructor(private schemeservice: SchemeService, private router: Router,private toast:NgToastService) { }

  ngOnInit(): void {
    this.GetType();
    this.GetCaste();
    this.GetAllScheme();

  }

  GetType() {
    debugger;
    this.schemeservice.GetUserType()
      .subscribe({
        next: (data) => {
          this.usertypelist = data as any[];
        }
      })
  }

  GetCaste() {
    debugger
    this.schemeservice.GetCaste()
      .subscribe({
        next: (data) => {
          this.castelist = data as any[];
        }
      })
  }

  OnSubmit() {
    debugger;

    if (this.model.userType==undefined) {
      this.isusertype = true;
    }
    else if (this.model.caste==undefined) {
      this.iscaste = true;
    }
    else if (this.model.gender==undefined) {
      this.isgender = true;
    }
    else if (this.model.maritalStatus==undefined) {
      this.ismaritialstatus = true;
    }
    else if (this.model.startAge=="0" || this.model.startAge==undefined || this.model.startAge=="" ) {
      this.isage = true;
    }
    else if (this.model.endAge=="0" || this.model.endAge==undefined || this.model.endAge=="" ) {
      this.isendge = true;
    }
    else if (this.model.title==null || this.model.title==undefined || this.model.title=="" ) {
      this.isschemetitle = true;
    }
    else if (this.model.description==null || this.model.description==undefined || this.model.description=="") {
      this.isschemedesc = true;
    }
    else if (this.model.documents==null || this.model.documents==undefined || this.model.documents=="") {
      this.isdocs = true;
    }
    

    else{

      if (this.model.id == null) {
        this.schemeservice.AddScheme(this.model)
          .subscribe({
            next: (data) => {
              this.toast.success({detail:"Success",summary:"Scheme Added Successfully",duration:3000})
              this.Clear();
              this.GetAllScheme();
            },
            error:(err=>{
              console.log(err);
            })
          })
      }
      else {
        this.schemeservice.EditScheme(this.model.id, this.model)
          .subscribe({
            next: (data) => {
              this.toast.success({detail:"Success",summary:"Scheme Updated Successfully",duration:3000})
              this.Clear();
              this.GetAllScheme();
            },
            error:(err=>{
              console.log(err);
            })
          })
      }
    }
  }

  Edit(slist: Scheme) {
    this.model = Object.assign({}, slist);
    this.isshow=true;
  }

  Delete(schemeid) {
    if (confirm("Are you sure to delete it?")) {
      this.schemeservice.DeleteScheme(schemeid)
        .subscribe({
          next: (data) => {
            this.toast.warning({detail:"Success",summary:"Scheme Deleted Successfully",duration:3000})
            this.Clear();
            this.GetAllScheme();
          },
          error:(err=>{
            console.log(err);
          })
        })
    }
  }

  GetAllScheme() {
    this.schemeservice.GetAllSchemes()
      .subscribe({
        next: (data) => {
          this.allschemelist = data as any[];
        }
      })
  }

  Clear() {
    this.model.userType = null;
    this.model.id = null;
    this.model.gender = null;
    this.model.schemetype = null;
    this.model.title = null;
    this.model.description = null;
    this.model.documents = null;
    this.model.caste = null;
    this.model.maritalStatus = null;
    this.model.startAge = null;
    this.model.endAge = null;
    this.model.schemeid = null;
    this.model.schemeid = null;

  this.isusertype = false;
  this.iscaste = false;
  this.ismaritialstatus = false;
  this.isschemetitle = false;
  this.isschemedesc = false;
  this.isage = false;
  this.isdocs = false;
  this.isgender = false;
  this.isshow = false;
  }
}