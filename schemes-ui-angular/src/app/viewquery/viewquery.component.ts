import { Component, OnInit, ViewChild, ElementRef } from '@angular/core';
import { Scheme } from '../scheme';
import { SchemeService } from '../scheme.service';

@Component({
  selector: 'app-viewquery',
  templateUrl: './viewquery.component.html',
  styleUrls: ['./viewquery.component.css']
})
export class ViewqueryComponent implements OnInit {

  @ViewChild('mySection')
  mySection!: ElementRef;
  
  querylist: any = {};
  model: any = {};
  hide: boolean = false;
  queryId:number=0;
  reply:string=""

  constructor(private schemeservice: SchemeService) { }

  ngOnInit(): void {
    this.getQuery();
  }

  Reply(queryid) {
    debugger;
    this.queryId = queryid;
    this.hide = !this.hide;
    setTimeout(() => {
      this.mySection.nativeElement.scrollIntoView({ behavior: 'smooth', block: 'start' });
    }, 50);
  }

  GReply() {
    debugger;
    const data ={
      reply:this.reply
    }
    if (this.reply == null || this.reply == "") {
      this.hide = false;
      alert("Error!! Reply can't be empty")
    }
    else {
      this.schemeservice.GiveReply(this.queryId,data)
        .subscribe({
          next: (data) => {
            alert(data);
            this.hide = false;
            this.ClearAll();
            this.getQuery();
          },
          error: (err) => {
            console.log(err);
            
          }
        })
    }
  }

  getQuery() {
    debugger;
    this.schemeservice.GetAllQuery()
      .subscribe({
        next: (data) => {
          this.querylist = data as any[];
        }
      })
  }

  ClearAll()
  {
    this.model.queryid="";
    this.model.reply="";
    this.model.memberid="";
    this.model.name="";
    this.model.schemeid="";
    this.model.schemetitle="";
    this.model.query="";
  }

}
