# Wallet Request Minimisation

Review a proposed identity request before a service asks for more information than it needs.

## Live demo

[Watch the walkthrough](docs/demo.webm). Run both services below to try it locally. There is no hosted version.

## Screenshots

![Checks queue](docs/screenshot.png)
![Scope check editor](docs/editor.png)

## Main features

- Search by title, team, notes or reference, filter by service type and progress, and sort by date, title, recorded value or work left.
- Create and edit items with unique references and two checked values.
- Review completed evidence and export it as CSV.

## Technology used

Angular, TypeScript, Java 21, Spring Boot, JDBC and H2.

## Installation instructions

Install Node.js 24, Java 21 and Maven. In `backend/`, run `mvn spring-boot:run`. In the project folder run `npm ci`, then `npm run dev`. Open the address printed by the frontend.

## Commercial licensing/contact

Contact [Amitesh2022](https://github.com/Amitesh2022) for commercial licensing.

## Business problem and users

Review a proposed identity request before a service asks for more information than it needs. [Official background](https://commission.europa.eu/topics/digital-economy-and-society/european-digital-identity_en).

## Key workflows

Add a scope check and update it after review. Approve only if the request fits within the documented field limit and the notes explain why each field is needed. This tool does not integrate with wallets or certify compliance. Open Approved scopes to read and export the evidence.

## Framework highlights

Angular uses signals, computed state and a standalone OnPush component.

## Java backend highlights

`GET /api/records` lists and searches records and supports a stage filter. `POST /api/records` creates, `PUT /api/records/{id}` updates, and `GET /api/health` reports service health. The backend checks the completion rule and rejects duplicate references.

## Architecture and state flow

The queue, editor, guide and results have separate hash routes. The frontend calls Spring Boot through the development proxy, displays the saved response and keeps records in H2 through a controller, service and JDBC data layer.

## Accessibility and responsive behaviour

The interface labels fields, shows keyboard focus, announces saves and errors, and stacks the queue on small screens.

## Verification commands

- `npm test`, `npm run lint --if-present` and `npm run build`.
- In `backend/`, run `mvn verify`.

## Structure

- `src/`: interface, state and frontend tests.
- `backend/`: Java API, rules, database and tests.
- `docs/`: screenshots and walkthrough.

## Tradeoffs

This sample uses fictional records in a single workspace without accounts or live integrations.

## Roadmap

Track review history and add an independent second review for completed records.
