import { Component, OnInit } from '@angular/core';
import { NgToastService } from 'ng-angular-popup';
import { Scheme } from '../scheme';
import { SchemeService } from '../scheme.service';

@Component({
  selector: 'app-addcaste',
  templateUrl: './addcaste.component.html',
  styleUrls: ['./addcaste.component.css']
})
export class AddcasteComponent implements OnInit {

  model: any = {};
  validcaste: boolean = false;
  castes: any = [];
  constructor(private schemeservice: SchemeService, private toast:NgToastService) { }

  ngOnInit(): void {
    this.GetCaste();
  }

  Submit() {
    if (this.model.caste == null || !/^[a-zA-Z ]+$/.test(this.model.caste)) {
      this.validcaste = true;
    }
    else {
      this.validcaste = false;
      this.model.caste = (this.model.caste).toLowerCase()
      debugger;
        this.schemeservice.AddCaste(this.model)
          .subscribe({
            next: (data) => {
            this.toast.success({detail:"Success",summary:"Caste Added Successfully",duration:3000})
              this.Clear();
              this.GetCaste();
            },
            error:(err=>{
              this.toast.error({detail:"Success",summary:"Something went wrong",duration:3000})
            })
          })
      }
    }

  Delete(casteid) {
    if (confirm("Are you sure to Delete it?")) {
      this.schemeservice.DeleteCaste(casteid)
        .subscribe({
          next: (data) => {
            this.toast.warning({detail:"Success",summary:"Caste Deleted Successfully",duration:3000})
            this.Clear();
            this.GetCaste();
          },
          error:(err=>{
            this.toast.error({detail:"Success",summary:"Something went wrong",duration:3000})
          })
        })
    }
  }

  GetCaste() {
    this.schemeservice.GetCaste()
      .subscribe({
        next: (data) => {
          this.castes = data as any[];
        }
      })
  }

  Clear() {
    this.model.id = null;
    this.model.caste = null;
  }
}
