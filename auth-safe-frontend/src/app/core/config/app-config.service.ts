import { Injectable, PLATFORM_ID, inject } from '@angular/core';
import { isPlatformBrowser } from '@angular/common';
import { HttpBackend, HttpClient } from '@angular/common/http';
import { firstValueFrom } from 'rxjs';

interface RuntimeAppConfig {
  apiUrl: string;
}

@Injectable({ providedIn: 'root' })
export class AppConfigService {
  private readonly platformId = inject(PLATFORM_ID);
  /** Plain HttpClient (no interceptors) so config load cannot create a DI cycle with AuthService. */
  private readonly http = new HttpClient(inject(HttpBackend));

  private _apiUrl = '/api';

  get apiUrl(): string {
    return this._apiUrl;
  }

  load(): Promise<void> {
    if (!isPlatformBrowser(this.platformId)) {
      return Promise.resolve();
    }

    return firstValueFrom(this.http.get<RuntimeAppConfig>('assets/config.json'))
      .then((config) => {
        const url = config?.apiUrl?.trim();
        if (url) {
          this._apiUrl = url.replace(/\/+$/, '');
        }
      })
      .catch(() => {
        this._apiUrl = '/api';
      });
  }
}
