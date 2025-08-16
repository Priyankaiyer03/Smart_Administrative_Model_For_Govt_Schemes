import { Component, OnInit } from '@angular/core';
import { NgToastService } from 'ng-angular-popup';
import { Scheme } from '../scheme';
import { SchemeService } from '../scheme.service';

@Component({
  selector: 'app-addtypes',
  templateUrl: './addtypes.component.html',
  styleUrls: ['./addtypes.component.css'],
})
export class AddtypesComponent implements OnInit {
  model: any = {};
  validtype: boolean = false;
  schemes: any = [];
  constructor(private schemeservice: SchemeService, private toast:NgToastService) {}

  ngOnInit(): void {
    this.GetSchemeTypes();
  }

  Submit() {
    if (
      this.model.userType == null ||
      this.model.userType == '' ||
      !/^[a-zA-Z ]+$/.test(this.model.userType)
    ) {
      this.validtype = true;
    } else {
      this.validtype = false;
      this.model.userType = (this.model.userType).toLowerCase()
      debugger;
      this.schemeservice.AddTypes(this.model).subscribe({
        next: (data) => {
          this.toast.success({detail:"Success",summary:"Added Successfully",duration:3000})
          this.Clear();
          this.GetSchemeTypes();
        },
        error: (err) => {
          this.toast.error({detail:"Error",summary:"Something went wrong!!!!",duration:3000})
        },
      });
    }
  }

  Delete(typeid) {
    if (confirm('Are you sure to delete it?')) {
      this.schemeservice.DeleteSchemeType(typeid).subscribe({
        next: (data) => {
          this.toast.warning({detail:"Success",summary:"Deleted Successfully",duration:3000})
          this.Clear();
          this.GetSchemeTypes();
        },
        error: (err) => {
          this.toast.error({detail:"Error",summary:"Something went wrong!!!!",duration:3000})
        },
      });
    }
  }

  GetSchemeTypes() {
    this.schemeservice.GetUserType().subscribe({
      next: (data) => {
        this.schemes = data as any[];
      },
    });
  }

  Clear() {
    this.model.id = null;
    this.model.userType = null;
  }
}
