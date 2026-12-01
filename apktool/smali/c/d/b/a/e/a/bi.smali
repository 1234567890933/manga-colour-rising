.class public final Lc/d/b/a/e/a/bi;
.super Ljava/lang/Object;
.source ""


# instance fields
.field public A:I

.field public final B:Ljava/lang/String;

.field public C:Z

.field public a:I

.field public b:Z

.field public c:Z

.field public d:I

.field public e:I

.field public f:I

.field public g:Ljava/lang/String;

.field public h:I

.field public i:I

.field public j:I

.field public k:Z

.field public l:I

.field public m:D

.field public n:Z

.field public o:Ljava/lang/String;

.field public p:Ljava/lang/String;

.field public final q:Z

.field public final r:Z

.field public final s:Ljava/lang/String;

.field public final t:Z

.field public final u:Z

.field public final v:Z

.field public final w:Ljava/lang/String;

.field public final x:Ljava/lang/String;

.field public y:F

.field public z:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/bi;->b(Landroid/content/Context;)V

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/bi;->c(Landroid/content/Context;)V

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/bi;->d(Landroid/content/Context;)V

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v1

    const-string v2, "geo:0,0?q=donuts"

    invoke-static {v0, v2}, Lc/d/b/a/e/a/bi;->e(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/pm/ResolveInfo;

    move-result-object v2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    move v2, v4

    :goto_0
    iput-boolean v2, p0, Lc/d/b/a/e/a/bi;->q:Z

    const-string v2, "http://www.google.com"

    invoke-static {v0, v2}, Lc/d/b/a/e/a/bi;->e(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/pm/ResolveInfo;

    move-result-object v2

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    move v3, v4

    :goto_1
    iput-boolean v3, p0, Lc/d/b/a/e/a/bi;->r:Z

    invoke-virtual {v1}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lc/d/b/a/e/a/bi;->s:Ljava/lang/String;

    .line 1
    sget-object v2, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v2, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 2
    invoke-static {}, Lc/d/b/a/e/a/im;->e()Z

    move-result v2

    iput-boolean v2, p0, Lc/d/b/a/e/a/bi;->t:Z

    invoke-static {p1}, Lb/v/c;->K(Landroid/content/Context;)Z

    move-result v2

    iput-boolean v2, p0, Lc/d/b/a/e/a/bi;->u:Z

    .line 3
    invoke-static {p1}, Lb/v/c;->y0(Landroid/content/Context;)Z

    move-result v2

    .line 4
    iput-boolean v2, p0, Lc/d/b/a/e/a/bi;->v:Z

    invoke-virtual {v1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lc/d/b/a/e/a/bi;->w:Ljava/lang/String;

    const-string v1, "market://details?id=com.google.android.gms.ads"

    invoke-static {v0, v1}, Lc/d/b/a/e/a/bi;->e(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/pm/ResolveInfo;

    move-result-object v0

    const-string v1, "."

    const/4 v2, 0x0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    iget-object v0, v0, Landroid/content/pm/ResolveInfo;->activityInfo:Landroid/content/pm/ActivityInfo;

    if-nez v0, :cond_3

    goto :goto_2

    :cond_3
    :try_start_0
    invoke-static {p1}, Lc/d/b/a/b/l/b;->a(Landroid/content/Context;)Lc/d/b/a/b/l/a;

    move-result-object v3

    iget-object v5, v0, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v3, v5, v4}, Lc/d/b/a/b/l/a;->b(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v3

    if-eqz v3, :cond_4

    iget v3, v3, Landroid/content/pm/PackageInfo;->versionCode:I

    iget-object v0, v0, Landroid/content/pm/ActivityInfo;->packageName:Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    add-int/lit8 v4, v4, 0xc

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    :cond_4
    :goto_2
    move-object v0, v2

    :goto_3
    iput-object v0, p0, Lc/d/b/a/e/a/bi;->x:Ljava/lang/String;

    :try_start_1
    invoke-static {p1}, Lc/d/b/a/b/l/b;->a(Landroid/content/Context;)Lc/d/b/a/b/l/a;

    move-result-object v0

    const-string v3, "com.android.vending"

    const/16 v4, 0x80

    .line 5
    iget-object v0, v0, Lc/d/b/a/b/l/a;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {v0, v3, v4}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 6
    iget v3, v0, Landroid/content/pm/PackageInfo;->versionCode:I

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    add-int/lit8 v4, v4, 0xc

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v4}, Ljava/lang/StringBuilder;-><init>(I)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :cond_5
    iput-object v2, p0, Lc/d/b/a/e/a/bi;->B:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    if-nez p1, :cond_6

    return-void

    :cond_6
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    if-nez p1, :cond_7

    return-void

    :cond_7
    iget v0, p1, Landroid/util/DisplayMetrics;->density:F

    iput v0, p0, Lc/d/b/a/e/a/bi;->y:F

    iget v0, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    iput v0, p0, Lc/d/b/a/e/a/bi;->z:I

    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    iput p1, p0, Lc/d/b/a/e/a/bi;->A:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lc/d/b/a/e/a/ci;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/bi;->b(Landroid/content/Context;)V

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/bi;->c(Landroid/content/Context;)V

    invoke-virtual {p0, p1}, Lc/d/b/a/e/a/bi;->d(Landroid/content/Context;)V

    sget-object v0, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    iput-object v0, p0, Lc/d/b/a/e/a/bi;->o:Ljava/lang/String;

    sget-object v0, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    iput-object v0, p0, Lc/d/b/a/e/a/bi;->p:Ljava/lang/String;

    invoke-static {p1}, Lc/d/b/a/e/a/q3;->a(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-boolean p1, p0, Lc/d/b/a/e/a/bi;->C:Z

    iget-boolean p1, p2, Lc/d/b/a/e/a/ci;->a:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/bi;->q:Z

    iget-boolean p1, p2, Lc/d/b/a/e/a/ci;->b:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/bi;->r:Z

    iget-object p1, p2, Lc/d/b/a/e/a/ci;->c:Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/e/a/bi;->s:Ljava/lang/String;

    iget-boolean p1, p2, Lc/d/b/a/e/a/ci;->d:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/bi;->t:Z

    iget-boolean p1, p2, Lc/d/b/a/e/a/ci;->e:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/bi;->u:Z

    iget-boolean p1, p2, Lc/d/b/a/e/a/ci;->f:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/bi;->v:Z

    iget-object p1, p2, Lc/d/b/a/e/a/ci;->g:Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/e/a/bi;->w:Ljava/lang/String;

    iget-object p1, p2, Lc/d/b/a/e/a/ci;->h:Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/e/a/bi;->x:Ljava/lang/String;

    iget-object p1, p2, Lc/d/b/a/e/a/ci;->i:Ljava/lang/String;

    iput-object p1, p0, Lc/d/b/a/e/a/bi;->B:Ljava/lang/String;

    iget p1, p2, Lc/d/b/a/e/a/ci;->l:F

    iput p1, p0, Lc/d/b/a/e/a/bi;->y:F

    iget p1, p2, Lc/d/b/a/e/a/ci;->m:I

    iput p1, p0, Lc/d/b/a/e/a/bi;->z:I

    iget p1, p2, Lc/d/b/a/e/a/ci;->n:I

    iput p1, p0, Lc/d/b/a/e/a/bi;->A:I

    return-void
.end method

.method public static e(Landroid/content/pm/PackageManager;Ljava/lang/String;)Landroid/content/pm/ResolveInfo;
    .locals 2

    :try_start_0
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.intent.action.VIEW"

    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    const/high16 p1, 0x10000

    invoke-virtual {p0, v0, p1}, Landroid/content/pm/PackageManager;->resolveActivity(Landroid/content/Intent;I)Landroid/content/pm/ResolveInfo;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 1
    sget-object p1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object p1, p1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    iget-object v0, p1, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object p1, p1, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v0, p1}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object p1

    const-string v0, "DeviceInfo.getResolveInfo"

    invoke-interface {p1, p0, v0}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    const/4 p0, 0x0

    return-object p0
.end method


# virtual methods
.method public final a()Lc/d/b/a/e/a/ci;
    .locals 21

    move-object/from16 v0, p0

    new-instance v19, Lc/d/b/a/e/a/ci;

    move-object/from16 v1, v19

    iget-boolean v2, v0, Lc/d/b/a/e/a/bi;->q:Z

    iget-boolean v3, v0, Lc/d/b/a/e/a/bi;->r:Z

    iget-object v4, v0, Lc/d/b/a/e/a/bi;->g:Ljava/lang/String;

    iget-object v5, v0, Lc/d/b/a/e/a/bi;->s:Ljava/lang/String;

    iget-boolean v6, v0, Lc/d/b/a/e/a/bi;->t:Z

    iget-boolean v7, v0, Lc/d/b/a/e/a/bi;->u:Z

    iget-boolean v8, v0, Lc/d/b/a/e/a/bi;->v:Z

    iget-object v9, v0, Lc/d/b/a/e/a/bi;->w:Ljava/lang/String;

    iget-object v10, v0, Lc/d/b/a/e/a/bi;->x:Ljava/lang/String;

    iget-object v11, v0, Lc/d/b/a/e/a/bi;->B:Ljava/lang/String;

    iget v12, v0, Lc/d/b/a/e/a/bi;->h:I

    iget v13, v0, Lc/d/b/a/e/a/bi;->i:I

    iget v14, v0, Lc/d/b/a/e/a/bi;->y:F

    iget v15, v0, Lc/d/b/a/e/a/bi;->z:I

    move-object/from16 v20, v1

    iget v1, v0, Lc/d/b/a/e/a/bi;->A:I

    move/from16 v16, v1

    iget-object v1, v0, Lc/d/b/a/e/a/bi;->o:Ljava/lang/String;

    move-object/from16 v17, v1

    iget-object v1, v0, Lc/d/b/a/e/a/bi;->p:Ljava/lang/String;

    move-object/from16 v18, v1

    move-object/from16 v1, v20

    invoke-direct/range {v1 .. v18}, Lc/d/b/a/e/a/ci;-><init>(ZZLjava/lang/String;Ljava/lang/String;ZZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIFIILjava/lang/String;Ljava/lang/String;)V

    return-object v19
.end method

.method public final b(Landroid/content/Context;)V
    .locals 3

    const-string v0, "audio"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/AudioManager;

    const/4 v0, 0x2

    if-eqz p1, :cond_0

    :try_start_0
    invoke-virtual {p1}, Landroid/media/AudioManager;->getMode()I

    move-result v1

    iput v1, p0, Lc/d/b/a/e/a/bi;->a:I

    invoke-virtual {p1}, Landroid/media/AudioManager;->isMusicActive()Z

    move-result v1

    iput-boolean v1, p0, Lc/d/b/a/e/a/bi;->b:Z

    invoke-virtual {p1}, Landroid/media/AudioManager;->isSpeakerphoneOn()Z

    move-result v1

    iput-boolean v1, p0, Lc/d/b/a/e/a/bi;->c:Z

    const/4 v1, 0x3

    invoke-virtual {p1, v1}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result v1

    iput v1, p0, Lc/d/b/a/e/a/bi;->d:I

    invoke-virtual {p1}, Landroid/media/AudioManager;->getRingerMode()I

    move-result v1

    iput v1, p0, Lc/d/b/a/e/a/bi;->e:I

    invoke-virtual {p1, v0}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/bi;->f:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 1
    sget-object v1, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v1, v1, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 2
    iget-object v2, v1, Lc/d/b/a/e/a/am;->e:Landroid/content/Context;

    iget-object v1, v1, Lc/d/b/a/e/a/am;->f:Lc/d/b/a/e/a/tm;

    invoke-static {v2, v1}, Lc/d/b/a/e/a/ih;->c(Landroid/content/Context;Lc/d/b/a/e/a/tm;)Lc/d/b/a/e/a/kh;

    move-result-object v1

    const-string v2, "DeviceInfo.gatherAudioInfo"

    invoke-interface {v1, p1, v2}, Lc/d/b/a/e/a/kh;->a(Ljava/lang/Throwable;Ljava/lang/String;)V

    :cond_0
    const/4 p1, -0x2

    .line 3
    iput p1, p0, Lc/d/b/a/e/a/bi;->a:I

    const/4 p1, 0x0

    iput-boolean p1, p0, Lc/d/b/a/e/a/bi;->b:Z

    iput-boolean p1, p0, Lc/d/b/a/e/a/bi;->c:Z

    iput p1, p0, Lc/d/b/a/e/a/bi;->d:I

    iput v0, p0, Lc/d/b/a/e/a/bi;->e:I

    iput p1, p0, Lc/d/b/a/e/a/bi;->f:I

    return-void
.end method

.method public final c(Landroid/content/Context;)V
    .locals 5
    .annotation build Landroid/annotation/TargetApi;
        value = 0x10
    .end annotation

    const-string v0, "phone"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/telephony/TelephonyManager;

    const-string v1, "connectivity"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/ConnectivityManager;

    invoke-virtual {v0}, Landroid/telephony/TelephonyManager;->getNetworkOperator()Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lc/d/b/a/e/a/bi;->g:Ljava/lang/String;

    invoke-static {}, Lb/v/c;->G()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    sget-object v2, Lc/d/b/a/e/a/w2;->U4:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v4, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v4, v4, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v4, v2}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroid/telephony/TelephonyManager;->getNetworkType()I

    move-result v2

    :goto_0
    iput v2, p0, Lc/d/b/a/e/a/bi;->i:I

    invoke-virtual {v0}, Landroid/telephony/TelephonyManager;->getPhoneType()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/bi;->j:I

    const/4 v0, -0x2

    iput v0, p0, Lc/d/b/a/e/a/bi;->h:I

    iput-boolean v3, p0, Lc/d/b/a/e/a/bi;->k:Z

    const/4 v0, -0x1

    iput v0, p0, Lc/d/b/a/e/a/bi;->l:I

    .line 3
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v2, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    const-string v2, "android.permission.ACCESS_NETWORK_STATE"

    .line 4
    invoke-static {p1, v2}, Lc/d/b/a/a/v/b/g1;->c(Landroid/content/Context;Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {v1}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Landroid/net/NetworkInfo;->getType()I

    move-result v0

    iput v0, p0, Lc/d/b/a/e/a/bi;->h:I

    invoke-virtual {p1}, Landroid/net/NetworkInfo;->getDetailedState()Landroid/net/NetworkInfo$DetailedState;

    move-result-object p1

    invoke-virtual {p1}, Landroid/net/NetworkInfo$DetailedState;->ordinal()I

    move-result p1

    iput p1, p0, Lc/d/b/a/e/a/bi;->l:I

    goto :goto_1

    :cond_1
    iput v0, p0, Lc/d/b/a/e/a/bi;->h:I

    :goto_1
    invoke-virtual {v1}, Landroid/net/ConnectivityManager;->isActiveNetworkMetered()Z

    move-result p1

    iput-boolean p1, p0, Lc/d/b/a/e/a/bi;->k:Z

    :cond_2
    return-void
.end method

.method public final d(Landroid/content/Context;)V
    .locals 5

    new-instance v0, Landroid/content/IntentFilter;

    const-string v1, "android.intent.action.BATTERY_CHANGED"

    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    const/4 v1, -0x1

    const-string v2, "status"

    invoke-virtual {p1, v2, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v2

    const-string v3, "level"

    invoke-virtual {p1, v3, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v3

    int-to-float v3, v3

    const-string v4, "scale"

    invoke-virtual {p1, v4, v1}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p1

    int-to-float p1, p1

    div-float/2addr v3, p1

    float-to-double v3, v3

    iput-wide v3, p0, Lc/d/b/a/e/a/bi;->m:D

    const/4 p1, 0x2

    const/4 v1, 0x1

    if-eq v2, p1, :cond_0

    const/4 p1, 0x5

    if-ne v2, p1, :cond_1

    :cond_0
    move v0, v1

    :cond_1
    iput-boolean v0, p0, Lc/d/b/a/e/a/bi;->n:Z

    return-void

    :cond_2
    const-wide/high16 v1, -0x4010000000000000L    # -1.0

    iput-wide v1, p0, Lc/d/b/a/e/a/bi;->m:D

    iput-boolean v0, p0, Lc/d/b/a/e/a/bi;->n:Z

    return-void
.end method
