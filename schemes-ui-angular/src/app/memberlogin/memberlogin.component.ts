import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { SchemeService } from '../scheme.service';

@Component({
  selector: 'app-memberlogin',
  templateUrl: './memberlogin.component.html',
  styleUrls: ['./memberlogin.component.css'],
})
export class MemberloginComponent implements OnInit {
  model: any = {};
  login: boolean = true;
  signup: boolean = false;
  validid: boolean = false;
  validpass: boolean = false;
  usertypelist: any = [];
  castelist: any = [];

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

  isusertype: boolean = false;
  iscaste: boolean = false;
  ismaritialstatus: boolean = false;
  isname: boolean = false;
  isaddress: boolean = false;
  isage: boolean = false;
  isaadhaar: boolean = false;
  isgender: boolean = false;
  isphone: boolean = false;

  constructor(private service: SchemeService, private router: Router) {}

  ngOnInit(): void {
    this.GetType();
    this.GetCaste();
  }

  changeid() {
    debugger;
    if (this.model.id && this.model.id.length > 0) {
      this.validid = false;
    }
    if (this.model.password && this.model.password.length > 0) {
      this.validpass = false;
    }
  }
  
  Signin() {
    const data = {
      id: this.model.id,
      password: this.model.password,
    };
    debugger;
    if (this.model.id == undefined || this.model.id == '') {
      this.validid = true;
      if (this.model.password == undefined || this.model.password == '') {
        this.validpass = true;
      }
    } else if (this.model.password == undefined || this.model.password == '') {
      this.validpass = true;
    } else {
      sessionStorage.setItem('userid', this.model.id);
      debugger;
      this.service.MemberLogin(data).subscribe({
        next: (data) => {
          this.router.navigate(['/memberdashboard']);
          this.model.memberlist = sessionStorage.getItem('userid');
          setTimeout(() => {
            alert('Logged In Successfully');
          }, 300);
        },
        error: (err) => {
          debugger
          console.log(err);
          alert(err.error.message);
        },
      });
    }
  }

  GetCaste() {
    this.service.GetCaste().subscribe({
      next: (data) => {
        this.castelist = data as any[];
        this.castelist = this.castelist.filter((obj) => obj.caste.toLowerCase() != 'all');
      },
    });
  }

  Register() {
    debugger;
    this.signup = !this.signup;
    this.login = !this.login;
  }

  GetType() {
    debugger;
    this.service.GetUserType().subscribe({
      next: (data) => {
        this.usertypelist = data as any[];
        //Removing usert typr 'all' type user from the list
        this.usertypelist = this.usertypelist.filter(
          (obj) => obj.userType.toLowerCase() != 'all'
        );
      },
    });
  }

  MemberRegister() {
    debugger
    if (
      this.model.name == null ||
      this.model.name == undefined ||
      this.model.name == '' ||
      !/^[a-zA-Z ]+$/.test(this.model.name)
    ) {
      this.isname = true;
    } else if (
      this.model.age == '0' ||
      this.model.age == undefined ||
      this.model.age == ''
    ) {
      this.isage = true;
    } else if (
      this.model.address == null ||
      this.model.address == undefined ||
      this.model.address == ''
    ) {
      this.isaddress = true;
    } else if (
      !/^\d{12}$/.test(this.model.aadharNo)
    ) {
      this.isaadhaar = true;
    } 
    else if (  this.model.phone === undefined
    ) {
      this.isphone = true;
    } else if (this.model.caste == undefined) {
      this.iscaste = true;
    } else if (this.model.gender == undefined) {
      this.isgender = true;
    } else if (this.model.maritalStatus == undefined) {
      this.ismaritialstatus = true;
    } else if (this.model.userType == undefined) {
      this.isusertype = true;
    } else {
      debugger;
      this.service.RegisterMember(this.model).subscribe({
        next: (data) => {
          console.log(data);
          alert("Member Id "+ data.id + " Password " + data.password)
          this.ClearAll();
        },
        error: (error) => {
          console.log(error);
          
        }
      });
    }
  }

  ClearAll() {
    this.model.name = '';
    this.model.address = '';
    this.model.aadharNo = '';
    this.model.phone = '';
    this.model.usertypeid = '';
    this.model.userType = '';
    this.model.age = '';
    this.model.caste = '';
    this.model.maritalStatus = '';
    this.model.gender = '';

    this.isusertype = false;
    this.iscaste = false;
    this.ismaritialstatus = false;
    this.isname = false;
    this.isaddress = false;
    this.isage = false;
    this.isaadhaar = false;
    this.isgender = false;
    this.isphone = false;
  }
}
