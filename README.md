
<div align="center">
  <table width="100%">
    <tr>
      <td align="center" bgcolor="#050505">
        <img src="assets/orbitt-logo.jpeg" width="100" alt="ORBITT Logo"/>
      </td>
    </tr>
  </table>

  <h1>ORBITT</h1>
  <p><strong>Offline Smartphone Anti-Theft and Recovery System</strong></p>
  <p><em>Security that revolves around you.</em></p>
</div>

---

ORBITT is an Android-based smartphone security project designed to help users respond to potential phone theft through SMS-based commands. It focuses on offline command communication, remote device actions, location retrieval, and emergency support.

## Project Overview

ORBITT uses SMS as its remote command channel, allowing a user to send predefined commands to the device without relying on an internet-based control server.

The application includes a PIN-based command format and a dashboard for accessing security settings, emergency contacts, and other app functions.

## Key Features

- **SMS-Based Remote Commands** — Send predefined commands to the device through SMS.
- **Location Retrieval** — Request the device's location and receive a location link.
- **Remote Alarm Control** — Trigger or stop the device's alarm remotely.
- **Contact Retrieval** — Request a saved contact's phone number.
- **Remote Lock** — Send a command to lock the device.
- **Battery Status** — Request the device's battery percentage.
- **Emergency Contacts** — Manage emergency contact details.
- **Theft Detection** — Includes a motion-based theft detection feature in the project design.

## System Architecture

The architecture illustrates the SMS command flow, PIN verification, command processing, Android components used for device actions, and SMS responses.

![ORBITT System Architecture](assets/architecture/system-architecture.png)

## Application Interface

The following screenshots show the application's interface and key screens.


<h2 align="center">✦ THE ORBITT EXPERIENCE ✦</h2>

<p align="center">
  <sub>EXPLORE THE INTERFACE · BUILT FOR SECURITY · DESIGNED FOR SIMPLICITY</sub>
</p>

<table>
  <tr>
    <td align="center" width="25%">
      <img src="https://img.shields.io/badge/01-GET_STARTED-101827?style=for-the-badge&labelColor=101827&color=00D9FF" /><br/><br/>
      <img src="assets/screenshots/splash-screen.jpeg" width="150" alt="ORBITT splash screen"/>
    </td>
    <td align="center" width="25%">
      <img src="https://img.shields.io/badge/02-HOME_HUB-101827?style=for-the-badge&labelColor=101827&color=8B5CF6" /><br/><br/>
      <img src="assets/screenshots/home-dashboard-1.jpeg" width="150" alt="ORBITT home dashboard"/>
    </td>
    <td align="center" width="25%">
      <img src="https://img.shields.io/badge/03-DASHBOARD-101827?style=for-the-badge&labelColor=101827&color=00D9FF" /><br/><br/>
      <img src="assets/screenshots/home-dashboard-2.jpeg" width="150" alt="ORBITT dashboard"/>
    </td>
    <td align="center" width="25%">
      <img src="https://img.shields.io/badge/04-SMS_COMMANDS-101827?style=for-the-badge&labelColor=101827&color=8B5CF6" /><br/><br/>
      <img src="assets/screenshots/sms-commands.jpeg" width="150" alt="ORBITT SMS commands"/>
    </td>
  </tr>
  <tr>
    <td align="center">
      <img src="https://img.shields.io/badge/05-SECURITY-101827?style=for-the-badge&labelColor=101827&color=8B5CF6" /><br/><br/>
      <img src="assets/screenshots/security.jpeg" width="150" alt="ORBITT security screen"/>
    </td>
    <td align="center">
      <img src="https://img.shields.io/badge/06-CONTACTS-101827?style=for-the-badge&labelColor=101827&color=00D9FF" /><br/><br/>
      <img src="assets/screenshots/emergency-contacts.jpeg" width="150" alt="ORBITT emergency contacts"/>
    </td>
    <td align="center">
      <img src="https://img.shields.io/badge/07-SETTINGS-101827?style=for-the-badge&labelColor=101827&color=8B5CF6" /><br/><br/>
      <img src="assets/screenshots/settings.jpeg" width="150" alt="ORBITT settings"/>
    </td>
    <td align="center">
      <img src="https://img.shields.io/badge/08-ABOUT_ORBITT-101827?style=for-the-badge&labelColor=101827&color=00D9FF" /><br/><br/>
      <img src="assets/screenshots/about-orbitt.jpeg" width="150" alt="About ORBITT"/>
    </td>
  </tr>
</table>

<p align="center">
  <sub>◈ ORBITT — SECURITY THAT REVOLVES AROUND YOU ◈</sub>
</p>


## SMS Command Reference

The application interface documents the following command formats:

| Command | Purpose |
|---|---|
| `ORBITT <PIN> GETLOCATION` | Request the device's location |
| `ORBITT <PIN> GETCONTACT <name>` | Retrieve a saved contact's number |
| `ORBITT <PIN> RING` | Trigger the device alarm |
| `ORBITT <PIN> RINGOFF` | Stop the alarm |
| `ORBITT <PIN> BATTERY` | Request battery percentage |
| `ORBITT <PIN> LOCK` | Lock the device |
| `ORBITT <PIN> LOCKMSG <text>` | Lock the device with a custom message |
| `TEST` | Check whether ORBITT responds |

## Technologies and Android Components

- **Programming Language:** Kotlin
- **Development Environment:** Android Studio
- **Platform:** Android
- **Android Components Referenced:** Broadcast Receivers, Foreground Services, SMS Manager, Location APIs, Contacts Provider, and Device Policy Manager.

## 💻 Implementation Highlights

Explore selected Kotlin implementation excerpts, including the SMS Broadcast Receiver and command-processing logic.

[View Implementation Excerpts →](docs/implementation-excerpts.md)

## Project Information

- **Project:** ORBITT
- **Version:** 1.0.0
- **Developed by:** Team CREOVATE
- **Institution:** Royal College of Engineering and Technology (RCET), Akkikavu, Kerala
- **Repository:**  [@afyyyie](https://github.com/afyyyie)
---

*ORBITT — Security that revolves around you.*
