import { Component, OnInit } from '@angular/core';
import { Router } from '@angular/router';
import { SchemeService } from '../scheme.service';

@Component({
  selector: 'app-adminlogin',
  templateUrl: './adminlogin.component.html',
  styleUrls: ['./adminlogin.component.css'],
})
export class AdminloginComponent implements OnInit {
  model: any = {};
  statusmsg: string = '';
  flag: boolean = true;
  validid: boolean = false;
  validpass: boolean = false;

  constructor(private schemeservice: SchemeService, private router: Router) {}

  ngOnInit(): void {}

  OnChange() {
    debugger;
    if (this.model.userid.length > 0) {
      this.validid = false;
    }
    if (this.model.password.length > 0) {
      this.validpass = false;
    }
  }

  Login() {
    const data = {
      id: this.model.id,
      password: this.model.password,
    };
    if (this.model.id == null || this.model.id == '') {
      this.validid = true;
      if (this.model.password == null || this.model.password == '') {
        this.validpass = true;
      }
    } else if (this.model.password == null || this.model.password == '') {
      this.validpass = true;
      this.validid = false;
    } else {
      sessionStorage.setItem('userid', 'this.model.id');
      this.schemeservice.AdminLogin(data).subscribe(
        (data) => {
          this.router.navigate(['/admindashboard']);
          setTimeout(() => {
            alert('Logged In Successfully');
          }, 300);
        },
        (error) => {
          this.flag = false;
          this.statusmsg = error.error.message;
        }
      );
    }
  }
}
