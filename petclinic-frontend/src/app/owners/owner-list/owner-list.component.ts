import {AfterViewInit, Component, OnInit, ViewChild} from '@angular/core';
import {OwnerService} from '../owner.service';
import {Owner} from '../owner';
import {OwnerPage} from '../owner-page';
import {Router} from '@angular/router';
import {MatPaginator} from '@angular/material/paginator';
import {MatSort, SortDirection} from '@angular/material/sort';
import {Observable} from 'rxjs';

@Component({
  selector: 'app-owner-list',
  templateUrl: './owner-list.component.html',
  styleUrls: ['./owner-list.component.css']
})
export class OwnerListComponent implements OnInit, AfterViewInit {
  errorMessage: string;
  lastName = '';
  owners: Owner[] = [];
  totalElements = 0;
  isOwnersDataReceived = false;

  pageIndex = 0;
  pageSize = 5;
  sortActive = 'name';
  sortDirection: SortDirection = 'asc';

  readonly displayedColumns = ['name', 'address', 'city', 'telephone', 'pets'];
  readonly pageSizeOptions = [5, 10, 20];

  @ViewChild(MatPaginator) paginator: MatPaginator;
  @ViewChild(MatSort) sort: MatSort;

  constructor(private router: Router, private ownerService: OwnerService) {
  }

  ngOnInit(): void {
    this.loadPage().subscribe(page => this.applyPage(page));
  }

  ngAfterViewInit(): void {
    // Sorting resets to the first page; both trigger a reload.
    this.sort.sortChange.subscribe(() => {
      this.sortActive = this.sort.active;
      this.sortDirection = this.sort.direction;
      this.pageIndex = 0;
      if (this.paginator) {
        this.paginator.pageIndex = 0;
      }
      this.loadPage().subscribe(page => this.applyPage(page));
    });

    this.paginator.page.subscribe(() => {
      this.pageIndex = this.paginator.pageIndex;
      this.pageSize = this.paginator.pageSize;
      this.loadPage().subscribe(page => this.applyPage(page));
    });
  }

  private loadPage(): Observable<OwnerPage> {
    const sortField = this.sortActive === 'name' ? 'lastName' : this.sortActive;
    const sort = sortField ? `${sortField},${this.sortDirection || 'asc'}` : '';
    return this.ownerService.getOwnersPage(this.lastName, this.pageIndex, this.pageSize, sort);
  }

  private applyPage(page: OwnerPage): void {
    this.owners = page.content;
    this.totalElements = page.totalElements;
    this.isOwnersDataReceived = true;
  }

  search(): void {
    this.pageIndex = 0;
    if (this.paginator) {
      this.paginator.pageIndex = 0;
    }
    this.loadPage().subscribe(page => this.applyPage(page));
  }

  onSelect(owner: Owner): void {
    this.router.navigate(['/owners', owner.id]);
  }

  addOwner(): void {
    this.router.navigate(['/owners/add']);
  }
}
