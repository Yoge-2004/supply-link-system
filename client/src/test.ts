// This file is required by karma.conf.js and loads the Angular and external exercise specs.

import 'zone.js/testing';
import { getTestBed } from '@angular/core/testing';
import {
  BrowserDynamicTestingModule,
  platformBrowserDynamicTesting
} from '@angular/platform-browser-dynamic/testing';

declare const require: {
  context(path: string, deep?: boolean, filter?: RegExp): {
    <T>(id: string): T;
    keys(): string[];
  };
};

getTestBed().initTestEnvironment(
  BrowserDynamicTestingModule,
  platformBrowserDynamicTesting(),
);

const appSpecs = require.context('./', true, /\.spec\.ts$/);
appSpecs.keys().forEach(appSpecs);

const day22Specs = require.context('../../test/frontend_tests', false, /^\.\/day_22\.spec\.ts$/);
day22Specs.keys().forEach(day22Specs);
