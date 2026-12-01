package c.d.b.a.e.a;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Person;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.AdService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Timer;
import tech.maryandrew.mangacolorizer.R;

/* JADX INFO: loaded from: classes.dex */
public final class dv0 extends ag {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4202c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xm0 f4203d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final sm f4204e;
    public final uu0 f;
    public final mk1 g;

    public dv0(Context context, uu0 uu0Var, sm smVar, xm0 xm0Var, mk1 mk1Var) {
        this.f4202c = context;
        this.f4203d = xm0Var;
        this.f4204e = smVar;
        this.f = uu0Var;
        this.g = mk1Var;
    }

    public static void D3(final Activity activity, final c.d.b.a.a.v.a.o oVar, final c.d.b.a.a.v.b.g0 g0Var, final uu0 uu0Var, final xm0 xm0Var, final mk1 mk1Var, final String str, final String str2) {
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
        AlertDialog.Builder builder = new AlertDialog.Builder(activity, uVar.f3186e.m());
        final Resources resourcesC = uVar.g.c();
        builder.setTitle(resourcesC == null ? "Open ad when you're back online." : resourcesC.getString(R.string.offline_opt_in_title)).setMessage(resourcesC == null ? "We'll send you a notification with a link to the advertiser site." : resourcesC.getString(R.string.offline_opt_in_message)).setPositiveButton(resourcesC == null ? "OK" : resourcesC.getString(R.string.offline_opt_in_confirm), new DialogInterface.OnClickListener(xm0Var, activity, mk1Var, uu0Var, str, g0Var, str2, resourcesC, oVar) { // from class: c.d.b.a.e.a.yu0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final xm0 f8640b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final Activity f8641c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final mk1 f8642d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final uu0 f8643e;
            public final String f;
            public final c.d.b.a.a.v.b.g0 g;
            public final String h;
            public final Resources i;
            public final c.d.b.a.a.v.a.o j;

            {
                this.f8640b = xm0Var;
                this.f8641c = activity;
                this.f8642d = mk1Var;
                this.f8643e = uu0Var;
                this.f = str;
                this.g = g0Var;
                this.h = str2;
                this.i = resourcesC;
                this.j = oVar;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                xm0 xm0Var2 = this.f8640b;
                Activity activity2 = this.f8641c;
                mk1 mk1Var2 = this.f8642d;
                uu0 uu0Var2 = this.f8643e;
                String str3 = this.f;
                c.d.b.a.a.v.b.g0 g0Var2 = this.g;
                String str4 = this.h;
                Resources resources = this.i;
                c.d.b.a.a.v.a.o oVar2 = this.j;
                if (xm0Var2 != null) {
                    HashMap map = new HashMap();
                    map.put("dialog_action", "confirm");
                    dv0.F3(activity2, xm0Var2, mk1Var2, uu0Var2, str3, "dialog_click", map);
                }
                try {
                    if (!g0Var2.zze(new c.d.b.a.c.b(activity2), str4, str3)) {
                        uu0Var2.c(str3);
                        if (xm0Var2 != null) {
                            dv0.E3(activity2, xm0Var2, mk1Var2, uu0Var2, str3, "offline_notification_worker_not_scheduled");
                        }
                    }
                } catch (RemoteException e2) {
                    b.v.c.p1("Failed to schedule offline notification poster.", e2);
                }
                c.d.b.a.a.v.u uVar2 = c.d.b.a.a.v.u.B;
                c.d.b.a.a.v.b.g1 g1Var2 = uVar2.f3184c;
                AlertDialog.Builder builder2 = new AlertDialog.Builder(activity2, uVar2.f3186e.m());
                builder2.setMessage(resources == null ? "You'll get a notification with the link when you're back online" : resources.getString(R.string.offline_opt_in_confirmation)).setOnCancelListener(new DialogInterface.OnCancelListener(oVar2) { // from class: c.d.b.a.e.a.bv0

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public final c.d.b.a.a.v.a.o f3806b;

                    {
                        this.f3806b = oVar2;
                    }

                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface2) {
                        c.d.b.a.a.v.a.o oVar3 = this.f3806b;
                        if (oVar3 != null) {
                            oVar3.a();
                        }
                    }
                });
                AlertDialog alertDialogCreate = builder2.create();
                alertDialogCreate.show();
                Timer timer = new Timer();
                timer.schedule(new cv0(alertDialogCreate, timer, oVar2), 3000L);
            }
        }).setNegativeButton(resourcesC == null ? "No thanks" : resourcesC.getString(R.string.offline_opt_in_decline), new DialogInterface.OnClickListener(uu0Var, str, xm0Var, activity, mk1Var, oVar) { // from class: c.d.b.a.e.a.zu0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final uu0 f8852b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f8853c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final xm0 f8854d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final Activity f8855e;
            public final mk1 f;
            public final c.d.b.a.a.v.a.o g;

            {
                this.f8852b = uu0Var;
                this.f8853c = str;
                this.f8854d = xm0Var;
                this.f8855e = activity;
                this.f = mk1Var;
                this.g = oVar;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                uu0 uu0Var2 = this.f8852b;
                String str3 = this.f8853c;
                xm0 xm0Var2 = this.f8854d;
                Activity activity2 = this.f8855e;
                mk1 mk1Var2 = this.f;
                c.d.b.a.a.v.a.o oVar2 = this.g;
                uu0Var2.c(str3);
                if (xm0Var2 != null) {
                    HashMap map = new HashMap();
                    map.put("dialog_action", "dismiss");
                    dv0.F3(activity2, xm0Var2, mk1Var2, uu0Var2, str3, "dialog_click", map);
                }
                if (oVar2 != null) {
                    oVar2.a();
                }
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener(uu0Var, str, xm0Var, activity, mk1Var, oVar) { // from class: c.d.b.a.e.a.av0

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final uu0 f3592b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final String f3593c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final xm0 f3594d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public final Activity f3595e;
            public final mk1 f;
            public final c.d.b.a.a.v.a.o g;

            {
                this.f3592b = uu0Var;
                this.f3593c = str;
                this.f3594d = xm0Var;
                this.f3595e = activity;
                this.f = mk1Var;
                this.g = oVar;
            }

            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                uu0 uu0Var2 = this.f3592b;
                String str3 = this.f3593c;
                xm0 xm0Var2 = this.f3594d;
                Activity activity2 = this.f3595e;
                mk1 mk1Var2 = this.f;
                c.d.b.a.a.v.a.o oVar2 = this.g;
                uu0Var2.c(str3);
                if (xm0Var2 != null) {
                    HashMap map = new HashMap();
                    map.put("dialog_action", "dismiss");
                    dv0.F3(activity2, xm0Var2, mk1Var2, uu0Var2, str3, "dialog_click", map);
                }
                if (oVar2 != null) {
                    oVar2.a();
                }
            }
        });
        builder.create().show();
    }

    public static void E3(Context context, xm0 xm0Var, mk1 mk1Var, uu0 uu0Var, String str, String str2) {
        F3(context, xm0Var, mk1Var, uu0Var, str, str2, new HashMap());
    }

    public static void F3(Context context, xm0 xm0Var, mk1 mk1Var, uu0 uu0Var, String str, String str2, Map<String, String> map) {
        String strA;
        if (((Boolean) ct2.j.f.a(w2.Z4)).booleanValue()) {
            lk1 lk1VarA = lk1.a(str2);
            lk1VarA.f5877a.put("gqi", str);
            c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
            c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
            lk1VarA.f5877a.put("device_connectivity", true == c.d.b.a.a.v.b.g1.f(context) ? "online" : "offline");
            lk1VarA.f5877a.put("event_timestamp", String.valueOf(uVar.j.a()));
            for (Map.Entry<String, String> entry : map.entrySet()) {
                lk1VarA.f5877a.put(entry.getKey(), entry.getValue());
            }
            strA = mk1Var.a(lk1VarA);
        } else {
            wm0 wm0VarA = xm0Var.a();
            wm0VarA.f8189a.put("gqi", str);
            wm0VarA.f8189a.put("action", str2);
            c.d.b.a.a.v.u uVar2 = c.d.b.a.a.v.u.B;
            c.d.b.a.a.v.b.g1 g1Var2 = uVar2.f3184c;
            wm0VarA.f8189a.put("device_connectivity", true == c.d.b.a.a.v.b.g1.f(context) ? "online" : "offline");
            wm0VarA.f8189a.put("event_timestamp", String.valueOf(uVar2.j.a()));
            for (Map.Entry<String, String> entry2 : map.entrySet()) {
                wm0VarA.f8189a.put(entry2.getKey(), entry2.getValue());
            }
            strA = wm0VarA.f8190b.f8395a.f4378e.a(wm0VarA.f8189a);
        }
        uu0Var.a(new su0(uu0Var, new xu0(c.d.b.a.a.v.u.B.j.a(), str, strA, 2)));
    }

    @Override // c.d.b.a.e.a.bg
    public final void g() {
        this.f.a(new ou0(this.f4204e));
    }

    @Override // c.d.b.a.e.a.bg
    public final void l0(Intent intent) {
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
            String stringExtra2 = intent.getStringExtra("gws_query_id");
            String stringExtra3 = intent.getStringExtra("uri");
            c.d.b.a.a.v.b.g1 g1Var = c.d.b.a.a.v.u.B.f3184c;
            boolean zF = c.d.b.a.a.v.b.g1.f(this.f4202c);
            HashMap map = new HashMap();
            char c2 = 2;
            if (stringExtra.equals("offline_notification_clicked")) {
                map.put("offline_notification_action", "offline_notification_clicked");
                c2 = true == zF ? (char) 1 : (char) 2;
                map.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                map.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                try {
                    Context context = this.f4202c;
                    Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                    if (launchIntentForPackage == null) {
                        launchIntentForPackage = new Intent("android.intent.action.VIEW");
                        launchIntentForPackage.setData(Uri.parse(stringExtra3));
                    }
                    launchIntentForPackage.addFlags(268435456);
                    context.startActivity(launchIntentForPackage);
                    map.put("olaa", "olas");
                } catch (ActivityNotFoundException unused) {
                    map.put("olaa", "olaf");
                }
            } else {
                map.put("offline_notification_action", "offline_notification_dismissed");
            }
            char c3 = c2;
            F3(this.f4202c, this.f4203d, this.g, this.f, stringExtra2, "offline_notification_action", map);
            try {
                SQLiteDatabase writableDatabase = this.f.getWritableDatabase();
                if (c3 == 1) {
                    this.f.f7793c.execute(new pu0(writableDatabase, stringExtra2, this.f4204e));
                } else {
                    uu0.d(writableDatabase, stringExtra2);
                }
            } catch (SQLiteException e2) {
                String strValueOf = String.valueOf(e2);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 51);
                sb.append("Failed to get writable offline buffering database: ");
                sb.append(strValueOf);
                b.v.c.n1(sb.toString());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.app.Notification$Builder] */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28, types: [android.net.Uri, java.lang.CharSequence, java.lang.String, long[]] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r2v16, types: [android.app.Notification$Builder] */
    /* JADX WARN: Type inference failed for: r2v17, types: [android.app.Notification$Builder] */
    /* JADX WARN: Type inference failed for: r2v23, types: [android.app.Notification$Builder] */
    /* JADX WARN: Type inference failed for: r2v28, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.app.Notification$Builder] */
    /* JADX WARN: Type inference failed for: r6v5, types: [android.app.Notification$Builder] */
    /* JADX WARN: Type inference failed for: r6v6, types: [android.app.Notification$Builder] */
    @Override // c.d.b.a.e.a.bg
    public final void p0(c.d.b.a.c.a aVar, String str, String str2) {
        int i;
        Bundle bundle;
        ?? r1;
        Context context = (Context) c.d.b.a.c.b.J1(aVar);
        c.d.b.a.a.v.u uVar = c.d.b.a.a.v.u.B;
        c.d.b.a.a.v.b.g1 g1Var = uVar.f3184c;
        if (b.v.c.F()) {
            NotificationChannel notificationChannel = new NotificationChannel("offline_notification_channel", "AdMob Offline Notifications", 2);
            notificationChannel.setShowBadge(false);
            ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        }
        Intent intent = new Intent();
        intent.setClass(context, AdService.class);
        intent.setAction("offline_notification_clicked");
        intent.putExtra("offline_notification_action", "offline_notification_clicked");
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str);
        PendingIntent pendingIntentA = pp1.a(context, 0, intent, 1140850688);
        Intent intent2 = new Intent();
        intent2.setClass(context, AdService.class);
        intent2.setAction("offline_notification_dismissed");
        intent2.putExtra("offline_notification_action", "offline_notification_dismissed");
        intent2.putExtra("gws_query_id", str2);
        PendingIntent pendingIntentA2 = pp1.a(context, 0, intent2, 1140850688);
        Resources resourcesC = uVar.g.c();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Notification notification = new Notification();
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        List arrayList4 = new ArrayList();
        String string = resourcesC == null ? "View the ad you saved when you were offline" : resourcesC.getString(R.string.offline_notification_title);
        String strSubSequence = string;
        if (string != null && string.length() > 5120) {
            strSubSequence = string;
            strSubSequence = string.subSequence(0, 5120);
        }
        ?? string2 = resourcesC == null ? "Tap to open ad" : resourcesC.getString(R.string.offline_notification_text);
        if (string2 != 0 && string2.length() > 5120) {
            string2 = string2.subSequence(0, 5120);
        }
        notification.flags |= 16;
        notification.deleteIntent = pendingIntentA2;
        notification.icon = context.getApplicationInfo().icon;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        int i2 = Build.VERSION.SDK_INT;
        new ArrayList();
        Bundle bundle2 = new Bundle();
        ?? builder = i2 >= 26 ? new Notification.Builder(context, "offline_notification_channel") : new Notification.Builder(context);
        builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(strSubSequence).setContentText(string2).setContentInfo(null).setContentIntent(pendingIntentA).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setLargeIcon((Bitmap) null).setNumber(0).setProgress(0, 0, false);
        builder.setSubText(null).setUsesChronometer(false).setPriority(0);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Objects.requireNonNull((b.i.b.g) it.next());
            Notification.Action.Builder builder2 = new Notification.Action.Builder((Icon) null, (CharSequence) null, (PendingIntent) null);
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("android.support.allowGeneratedReplies", false);
            if (i2 >= 24) {
                builder2.setAllowGeneratedReplies(false);
            }
            bundle3.putInt("android.support.action.semanticAction", 0);
            if (i2 >= 28) {
                builder2.setSemanticAction(0);
            }
            if (i2 >= 29) {
                builder2.setContextual(false);
            }
            bundle3.putBoolean("android.support.action.showsUserInterface", false);
            builder2.addExtras(bundle3);
            builder.addAction(builder2.build());
        }
        builder.setShowWhen(true);
        builder.setLocalOnly(false).setGroup(null).setGroupSummary(false).setSortKey(null);
        builder.setCategory(null).setColor(0).setVisibility(0).setPublicVersion(null).setSound(notification.sound, notification.audioAttributes);
        if (i2 < 28) {
            arrayList4 = b.i.b.h.a(b.i.b.h.b(arrayList2), arrayList4);
        }
        if (arrayList4 != null && !arrayList4.isEmpty()) {
            Iterator it2 = arrayList4.iterator();
            while (it2.hasNext()) {
                builder.addPerson((String) it2.next());
            }
        }
        if (arrayList3.size() > 0) {
            bundle = new Bundle();
            Bundle bundle4 = bundle.getBundle("android.car.EXTENSIONS");
            if (bundle4 == null) {
                bundle4 = new Bundle();
            }
            Bundle bundle5 = new Bundle(bundle4);
            Bundle bundle6 = new Bundle();
            int i3 = 0;
            while (i3 < arrayList3.size()) {
                String string3 = Integer.toString(i3);
                b.i.b.g gVar = (b.i.b.g) arrayList3.get(i3);
                Object obj = b.i.b.i.f1376a;
                Bundle bundle7 = new Bundle();
                Objects.requireNonNull(gVar);
                bundle7.putInt("icon", 0);
                bundle7.putCharSequence("title", null);
                bundle7.putParcelable("actionIntent", null);
                Bundle bundle8 = new Bundle();
                bundle8.putBoolean("android.support.allowGeneratedReplies", false);
                bundle7.putBundle("extras", bundle8);
                bundle7.putParcelableArray("remoteInputs", b.i.b.i.a(null));
                bundle7.putBoolean("showsUserInterface", false);
                bundle7.putInt("semanticAction", 0);
                bundle6.putBundle(string3, bundle7);
                i3++;
                arrayList3 = arrayList3;
            }
            bundle4.putBundle("invisible_actions", bundle6);
            bundle5.putBundle("invisible_actions", bundle6);
            bundle.putBundle("android.car.EXTENSIONS", bundle4);
            bundle2.putBundle("android.car.EXTENSIONS", bundle5);
            i = 24;
        } else {
            i = 24;
            bundle = null;
        }
        if (i2 >= i) {
            r1 = 0;
            builder.setExtras(bundle).setRemoteInputHistory(null);
        } else {
            r1 = 0;
        }
        if (i2 >= 26) {
            builder.setBadgeIconType(0).setSettingsText(r1).setShortcutId(r1).setTimeoutAfter(0L).setGroupAlertBehavior(0);
            if (!TextUtils.isEmpty("offline_notification_channel")) {
                builder.setSound(r1).setDefaults(0).setLights(0, 0, 0).setVibrate(r1);
            }
        }
        if (i2 >= 28) {
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Objects.requireNonNull((b.i.b.k) it3.next());
                builder.addPerson(new Person.Builder().setName(null).setIcon(null).setUri(null).setKey(null).setBot(false).setImportant(false).build());
            }
        }
        if (i2 >= 29) {
            builder.setAllowSystemGeneratedContextualActions(true);
            builder.setBubbleMetadata(null);
        }
        if (i2 < 26 && i2 < 24) {
            builder.setExtras(bundle2);
        }
        notificationManager.notify(str2, 54321, builder.build());
        F3(this.f4202c, this.f4203d, this.g, this.f, str2, "offline_notification_impression", new HashMap());
    }
}
