import { Component, OnInit, ViewChild } from '@angular/core';
import { Scheme } from '../scheme';
import { SchemeService } from '../scheme.service';

@Component({
  selector: 'app-myapplication',
  templateUrl: './myapplication.component.html',
  styleUrls: ['./myapplication.component.css'],
})
export class MyapplicationComponent implements OnInit {
  @ViewChild('fileInput') fileInput: any;

  myapplist: any = [];
  model: any = {};
  myFile:string="";

  constructor(private service: SchemeService) {}

  ngOnInit(): void {
    this.GetAllApp();
  }

  GetAllApp() {
    debugger;
    this.service.GetMyApplication(sessionStorage.getItem('userid')).subscribe({
      next: (data) => {
        this.myapplist = data as any[];
        console.log(data);
      },
      error: (err) => {
        console.log(err);
      },
    });
  }

  getFile(e) {
    debugger;
    // console.log (e.target.files);
    this.myFile = e.target.files[0];
  }

  // Delete(list: Scheme) {
  //   if (confirm('Are you sure?')) {
  //     this.model = Object.assign({}, list);
  //     if (this.model.appstatus == 'pending') {
  //       this.model.condition = 'delete';
  //       this.service.AppAction(this.model).subscribe({
  //         next: (data) => {
  //           this.GetAllApp();
  //           this.Clear();
  //           alert(data.Message);
  //         },
  //       });
  //     } else if (this.model.appstatus == 'approved') {
  //       alert("Can't Delete, Application Already Approved");
  //     } else {
  //       alert("Can't Delete, Application Already Rejected");
  //     }
  //   }
  // }

  Clear() {
    this.model.applicationid = '';
    this.model.schemeid = '';
    this.model.memberid = '';
    this.model.schemetitle = '';
    this.model.name = '';
    this.model.appstatus = '';
    this.model.condition = '';
  }

  UploadFile(applicationId) {
    const frmData = new FormData();
    frmData.append('file', this.myFile);

    debugger;
    this.service.UploadFile(applicationId, frmData).subscribe({
      next: (data) => {
        alert(data);
        this.myFile = "";
        this.fileInput.nativeElement.value = '';
      },
      error: (err) => {
        console.log(err);
      },
    });
  }
}
