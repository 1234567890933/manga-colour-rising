.class public final Lc/d/b/a/e/a/m8;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/f8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/f8<",
        "Lc/d/b/a/e/a/ir;",
        ">;"
    }
.end annotation


# static fields
.field public static final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final a:Lc/d/b/a/a/v/d;

.field public final b:Lc/d/b/a/e/a/of;

.field public final c:Lc/d/b/a/e/a/fk0;


# direct methods
.method public static constructor <clinit>()V
    .locals 7

    const-string v0, "resize"

    const-string v1, "playVideo"

    const-string v2, "storePicture"

    const-string v3, "createCalendarEvent"

    const-string v4, "setOrientationProperties"

    const-string v5, "closeResizedAd"

    const-string v6, "unload"

    filled-new-array/range {v0 .. v6}, [Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x7

    new-array v2, v1, [Ljava/lang/Integer;

    const/4 v3, 0x1

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    const/4 v5, 0x0

    aput-object v4, v2, v5

    const/4 v4, 0x2

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v2, v3

    const/4 v3, 0x3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v2, v4

    const/4 v4, 0x4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v2, v3

    const/4 v3, 0x5

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v2, v4

    const/4 v4, 0x6

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    aput-object v6, v2, v3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    aput-object v3, v2, v4

    .line 1
    new-instance v3, Lb/f/a;

    invoke-direct {v3, v1}, Lb/f/a;-><init>(I)V

    :goto_0
    if-ge v5, v1, :cond_0

    .line 2
    aget-object v4, v0, v5

    aget-object v6, v2, v5

    invoke-interface {v3, v4, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_0
    invoke-static {v3}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    .line 3
    sput-object v0, Lc/d/b/a/e/a/m8;->d:Ljava/util/Map;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/a/v/d;Lc/d/b/a/e/a/of;Lc/d/b/a/e/a/fk0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/m8;->a:Lc/d/b/a/a/v/d;

    iput-object p2, p0, Lc/d/b/a/e/a/m8;->b:Lc/d/b/a/e/a/of;

    iput-object p3, p0, Lc/d/b/a/e/a/m8;->c:Lc/d/b/a/e/a/fk0;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/util/Map;)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    move-object/from16 v2, p1

    check-cast v2, Lc/d/b/a/e/a/ir;

    const-string v3, "a"

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    sget-object v4, Lc/d/b/a/e/a/m8;->d:Ljava/util/Map;

    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const/4 v4, 0x6

    const/4 v5, 0x7

    const/4 v6, 0x5

    const/4 v7, 0x1

    if-eq v3, v6, :cond_45

    if-eq v3, v5, :cond_44

    iget-object v8, v1, Lc/d/b/a/e/a/m8;->a:Lc/d/b/a/a/v/d;

    invoke-virtual {v8}, Lc/d/b/a/a/v/d;->a()Z

    move-result v8

    if-eqz v8, :cond_43

    const/4 v8, 0x4

    const/4 v9, 0x3

    const/4 v10, 0x0

    if-eq v3, v7, :cond_16

    const v11, 0x7f1200c2

    const v12, 0x7f1200c1

    if-eq v3, v9, :cond_8

    if-eq v3, v8, :cond_1

    if-eq v3, v6, :cond_45

    if-eq v3, v4, :cond_0

    if-eq v3, v5, :cond_44

    const-string v0, "Unknown MRAID command called."

    invoke-static {v0}, Lb/v/c;->s1(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, v1, Lc/d/b/a/e/a/m8;->b:Lc/d/b/a/e/a/of;

    invoke-virtual {v0, v7}, Lc/d/b/a/e/a/of;->f(Z)V

    return-void

    :cond_1
    new-instance v3, Lc/d/b/a/e/a/mf;

    invoke-direct {v3, v2, v0}, Lc/d/b/a/e/a/mf;-><init>(Lc/d/b/a/e/a/ir;Ljava/util/Map;)V

    .line 1
    iget-object v0, v3, Lc/d/b/a/e/a/mf;->d:Landroid/content/Context;

    if-nez v0, :cond_2

    const-string v0, "Activity context is not available."

    goto :goto_0

    .line 2
    :cond_2
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    const-string v4, "Context can not be null"

    .line 3
    invoke-static {v0, v4}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    new-instance v4, Landroid/content/Intent;

    const-string v5, "android.intent.action.INSERT"

    invoke-direct {v4, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v5, "vnd.android.cursor.dir/event"

    invoke-virtual {v4, v5}, Landroid/content/Intent;->setType(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v4

    const-string v5, "Intent can not be null"

    .line 5
    invoke-static {v4, v5}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {v0, v4, v10}, Landroid/content/pm/PackageManager;->queryIntentActivities(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    xor-int/2addr v0, v7

    if-nez v0, :cond_3

    const-string v0, "This feature is not available on the device."

    .line 6
    :goto_0
    invoke-virtual {v3, v0}, Lc/d/b/a/e/a/uf;->b(Ljava/lang/String;)V

    goto :goto_5

    :cond_3
    iget-object v0, v3, Lc/d/b/a/e/a/mf;->d:Landroid/content/Context;

    new-instance v4, Landroid/app/AlertDialog$Builder;

    invoke-direct {v4, v0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    .line 7
    iget-object v0, v2, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 8
    invoke-virtual {v0}, Lc/d/b/a/e/a/am;->c()Landroid/content/res/Resources;

    move-result-object v0

    if-eqz v0, :cond_4

    const v2, 0x7f1200c3

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_4
    const-string v2, "Create calendar event"

    :goto_1
    invoke-virtual {v4, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    if-eqz v0, :cond_5

    const v2, 0x7f1200c4

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    goto :goto_2

    :cond_5
    const-string v2, "Allow Ad to create a calendar event?"

    :goto_2
    invoke-virtual {v4, v2}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    if-eqz v0, :cond_6

    invoke-virtual {v0, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v2

    goto :goto_3

    :cond_6
    const-string v2, "Accept"

    :goto_3
    new-instance v5, Lc/d/b/a/e/a/kf;

    invoke-direct {v5, v3}, Lc/d/b/a/e/a/kf;-><init>(Lc/d/b/a/e/a/mf;)V

    invoke-virtual {v4, v2, v5}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    if-eqz v0, :cond_7

    invoke-virtual {v0, v11}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_4

    :cond_7
    const-string v0, "Decline"

    :goto_4
    new-instance v2, Lc/d/b/a/e/a/lf;

    invoke-direct {v2, v3}, Lc/d/b/a/e/a/lf;-><init>(Lc/d/b/a/e/a/mf;)V

    invoke-virtual {v4, v0, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v4}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V

    :goto_5
    return-void

    .line 9
    :cond_8
    new-instance v3, Lc/d/b/a/e/a/sf;

    invoke-direct {v3, v2, v0}, Lc/d/b/a/e/a/sf;-><init>(Lc/d/b/a/e/a/ir;Ljava/util/Map;)V

    .line 10
    iget-object v0, v3, Lc/d/b/a/e/a/sf;->d:Landroid/content/Context;

    if-nez v0, :cond_9

    const-string v0, "Activity context is not available"

    goto/16 :goto_d

    .line 11
    :cond_9
    sget-object v2, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v2, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    const-string v4, "Context can not be null"

    .line 12
    invoke-static {v0, v4}, Lb/v/c;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    new-instance v4, Lc/d/b/a/e/a/f2;

    invoke-direct {v4}, Lc/d/b/a/e/a/f2;-><init>()V

    invoke-static {v0, v4}, Lb/v/c;->o0(Landroid/content/Context;Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_a

    invoke-static {v0}, Lc/d/b/a/b/l/b;->a(Landroid/content/Context;)Lc/d/b/a/b/l/a;

    move-result-object v0

    .line 14
    iget-object v0, v0, Lc/d/b/a/b/l/a;->a:Landroid/content/Context;

    const-string v4, "android.permission.WRITE_EXTERNAL_STORAGE"

    invoke-virtual {v0, v4}, Landroid/content/Context;->checkCallingOrSelfPermission(Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_a

    goto :goto_6

    :cond_a
    move v7, v10

    :goto_6
    if-nez v7, :cond_b

    const-string v0, "Feature is not supported by the device."

    goto/16 :goto_d

    .line 15
    :cond_b
    iget-object v0, v3, Lc/d/b/a/e/a/sf;->c:Ljava/util/Map;

    const-string v4, "iurl"

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_c

    const-string v0, "Image url cannot be empty."

    goto/16 :goto_d

    :cond_c
    invoke-static {v0}, Landroid/webkit/URLUtil;->isValidUrl(Ljava/lang/String;)Z

    move-result v4

    if-nez v4, :cond_e

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "Invalid image url: "

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-eqz v4, :cond_d

    goto/16 :goto_c

    :cond_d
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    goto/16 :goto_d

    :cond_e
    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    invoke-virtual {v4}, Landroid/net/Uri;->getLastPathSegment()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_f

    goto :goto_b

    :cond_f
    const-string v5, "([^\\s]+(\\.(?i)(jpg|png|gif|bmp|webp))$)"

    invoke-virtual {v4, v5}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_14

    .line 16
    iget-object v2, v2, Lc/d/b/a/a/v/u;->g:Lc/d/b/a/e/a/am;

    .line 17
    invoke-virtual {v2}, Lc/d/b/a/e/a/am;->c()Landroid/content/res/Resources;

    move-result-object v2

    iget-object v5, v3, Lc/d/b/a/e/a/sf;->d:Landroid/content/Context;

    new-instance v6, Landroid/app/AlertDialog$Builder;

    invoke-direct {v6, v5}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    if-eqz v2, :cond_10

    const v5, 0x7f1200bf

    invoke-virtual {v2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    goto :goto_7

    :cond_10
    const-string v5, "Save image"

    :goto_7
    invoke-virtual {v6, v5}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    if-eqz v2, :cond_11

    const v5, 0x7f1200c0

    invoke-virtual {v2, v5}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    goto :goto_8

    :cond_11
    const-string v5, "Allow Ad to store image in Picture gallery?"

    :goto_8
    invoke-virtual {v6, v5}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    if-eqz v2, :cond_12

    invoke-virtual {v2, v12}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v5

    goto :goto_9

    :cond_12
    const-string v5, "Accept"

    :goto_9
    new-instance v7, Lc/d/b/a/e/a/qf;

    invoke-direct {v7, v3, v0, v4}, Lc/d/b/a/e/a/qf;-><init>(Lc/d/b/a/e/a/sf;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v6, v5, v7}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    if-eqz v2, :cond_13

    invoke-virtual {v2, v11}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    goto :goto_a

    :cond_13
    const-string v0, "Decline"

    :goto_a
    new-instance v2, Lc/d/b/a/e/a/rf;

    invoke-direct {v2, v3}, Lc/d/b/a/e/a/rf;-><init>(Lc/d/b/a/e/a/sf;)V

    invoke-virtual {v6, v0, v2}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v6}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V

    goto :goto_e

    :cond_14
    :goto_b
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "Image type not recognized: "

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-eqz v4, :cond_15

    :goto_c
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_d

    :cond_15
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_d
    invoke-virtual {v3, v0}, Lc/d/b/a/e/a/uf;->b(Ljava/lang/String;)V

    :goto_e
    return-void

    .line 18
    :cond_16
    iget-object v2, v1, Lc/d/b/a/e/a/m8;->b:Lc/d/b/a/e/a/of;

    .line 19
    iget-object v3, v2, Lc/d/b/a/e/a/of;->k:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-object v4, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    if-nez v4, :cond_17

    const-string v0, "Not an activity context. Cannot resize."

    :goto_f
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/uf;->b(Ljava/lang/String;)V

    goto/16 :goto_25

    :cond_17
    iget-object v4, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    invoke-interface {v4}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v4

    if-nez v4, :cond_18

    const-string v0, "Webview is not yet available, size is not set."

    goto :goto_f

    :cond_18
    iget-object v4, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    invoke-interface {v4}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v4

    invoke-virtual {v4}, Lc/d/b/a/e/a/ws;->d()Z

    move-result v4

    if-eqz v4, :cond_19

    const-string v0, "Is interstitial. Cannot resize an interstitial."

    goto :goto_f

    :cond_19
    iget-object v4, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    invoke-interface {v4}, Lc/d/b/a/e/a/ir;->M()Z

    move-result v4

    if-nez v4, :cond_41

    const-string v4, "width"

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_1a

    .line 20
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    const-string v4, "width"

    .line 21
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, Lc/d/b/a/a/v/b/g1;->l(Ljava/lang/String;)I

    move-result v4

    iput v4, v2, Lc/d/b/a/e/a/of;->j:I

    :cond_1a
    const-string v4, "height"

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_1b

    .line 22
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    const-string v4, "height"

    .line 23
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, Lc/d/b/a/a/v/b/g1;->l(Ljava/lang/String;)I

    move-result v4

    iput v4, v2, Lc/d/b/a/e/a/of;->g:I

    :cond_1b
    const-string v4, "offsetX"

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_1c

    .line 24
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    const-string v4, "offsetX"

    .line 25
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, Lc/d/b/a/a/v/b/g1;->l(Ljava/lang/String;)I

    move-result v4

    iput v4, v2, Lc/d/b/a/e/a/of;->h:I

    :cond_1c
    const-string v4, "offsetY"

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_1d

    .line 26
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    const-string v4, "offsetY"

    .line 27
    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, Lc/d/b/a/a/v/b/g1;->l(Ljava/lang/String;)I

    move-result v4

    iput v4, v2, Lc/d/b/a/e/a/of;->i:I

    :cond_1d
    const-string v4, "allowOffscreen"

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_1e

    const-string v4, "allowOffscreen"

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-static {v4}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result v4

    iput-boolean v4, v2, Lc/d/b/a/e/a/of;->d:Z

    :cond_1e
    const-string v4, "customClosePosition"

    invoke-interface {v0, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_1f

    iput-object v0, v2, Lc/d/b/a/e/a/of;->c:Ljava/lang/String;

    :cond_1f
    iget v0, v2, Lc/d/b/a/e/a/of;->j:I

    if-ltz v0, :cond_40

    iget v0, v2, Lc/d/b/a/e/a/of;->g:I

    if-ltz v0, :cond_40

    iget-object v0, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    if-eqz v0, :cond_3f

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v4

    if-nez v4, :cond_20

    goto/16 :goto_24

    .line 28
    :cond_20
    sget-object v4, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v4, v4, Lc/d/b/a/a/v/u;->c:Lc/d/b/a/a/v/b/g1;

    .line 29
    iget-object v4, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    invoke-static {v4}, Lc/d/b/a/a/v/b/g1;->s(Landroid/app/Activity;)[I

    move-result-object v4

    iget-object v5, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    invoke-static {v5}, Lc/d/b/a/a/v/b/g1;->p(Landroid/app/Activity;)[I

    move-result-object v5

    aget v10, v4, v10

    aget v4, v4, v7

    iget v11, v2, Lc/d/b/a/e/a/of;->j:I

    const/4 v12, 0x2

    const/16 v13, 0x32

    if-lt v11, v13, :cond_32

    if-le v11, v10, :cond_21

    goto/16 :goto_18

    :cond_21
    iget v14, v2, Lc/d/b/a/e/a/of;->g:I

    if-lt v14, v13, :cond_31

    if-le v14, v4, :cond_22

    goto/16 :goto_17

    :cond_22
    if-ne v14, v4, :cond_23

    if-ne v11, v10, :cond_23

    const-string v4, "Cannot resize to a full-screen ad."

    goto/16 :goto_19

    :cond_23
    iget-boolean v4, v2, Lc/d/b/a/e/a/of;->d:Z

    if-eqz v4, :cond_2c

    iget-object v4, v2, Lc/d/b/a/e/a/of;->c:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    move-result v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    sparse-switch v15, :sswitch_data_0

    goto :goto_10

    :sswitch_0
    const-string v15, "top-center"

    invoke-virtual {v4, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_24

    move v4, v7

    goto :goto_11

    :sswitch_1
    const-string v15, "bottom-center"

    invoke-virtual {v4, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_24

    move v4, v8

    goto :goto_11

    :sswitch_2
    const-string v15, "bottom-right"

    invoke-virtual {v4, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_24

    move v4, v6

    goto :goto_11

    :sswitch_3
    const-string v15, "bottom-left"

    invoke-virtual {v4, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_24

    move v4, v9

    goto :goto_11

    :sswitch_4
    const-string v15, "top-left"

    invoke-virtual {v4, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_24

    const/4 v4, 0x0

    goto :goto_11

    :sswitch_5
    const-string v15, "center"

    invoke-virtual {v4, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_24

    move v4, v12

    goto :goto_11

    :cond_24
    :goto_10
    const/4 v4, -0x1

    :goto_11
    if-eqz v4, :cond_2a

    if-eq v4, v7, :cond_29

    if-eq v4, v12, :cond_28

    if-eq v4, v9, :cond_27

    if-eq v4, v8, :cond_26

    if-eq v4, v6, :cond_25

    :try_start_1
    iget v4, v2, Lc/d/b/a/e/a/of;->e:I

    iget v14, v2, Lc/d/b/a/e/a/of;->h:I

    const/16 v15, -0x32

    invoke-static {v4, v14, v11, v15}, Lc/a/a/a/a;->b(IIII)I

    move-result v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget v11, v2, Lc/d/b/a/e/a/of;->f:I

    goto :goto_13

    :cond_25
    :try_start_2
    iget v4, v2, Lc/d/b/a/e/a/of;->e:I

    iget v15, v2, Lc/d/b/a/e/a/of;->h:I

    const/16 v6, -0x32

    invoke-static {v4, v15, v11, v6}, Lc/a/a/a/a;->b(IIII)I

    move-result v4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    iget v6, v2, Lc/d/b/a/e/a/of;->f:I

    goto :goto_12

    :cond_26
    :try_start_3
    iget v4, v2, Lc/d/b/a/e/a/of;->e:I

    iget v6, v2, Lc/d/b/a/e/a/of;->h:I

    add-int/2addr v4, v6

    shr-int/lit8 v6, v11, 0x1

    add-int/2addr v4, v6

    add-int/lit8 v4, v4, -0x19

    iget v6, v2, Lc/d/b/a/e/a/of;->f:I

    goto :goto_12

    :cond_27
    iget v4, v2, Lc/d/b/a/e/a/of;->e:I

    iget v6, v2, Lc/d/b/a/e/a/of;->h:I

    add-int/2addr v4, v6

    iget v6, v2, Lc/d/b/a/e/a/of;->f:I

    :goto_12
    iget v11, v2, Lc/d/b/a/e/a/of;->i:I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const/16 v15, -0x32

    invoke-static {v6, v11, v14, v15}, Lc/a/a/a/a;->b(IIII)I

    move-result v6

    goto :goto_14

    :cond_28
    :try_start_4
    iget v4, v2, Lc/d/b/a/e/a/of;->e:I

    iget v6, v2, Lc/d/b/a/e/a/of;->h:I

    add-int/2addr v4, v6

    shr-int/lit8 v6, v11, 0x1

    add-int/2addr v4, v6

    add-int/lit8 v4, v4, -0x19

    iget v6, v2, Lc/d/b/a/e/a/of;->f:I

    iget v11, v2, Lc/d/b/a/e/a/of;->i:I

    add-int/2addr v6, v11

    shr-int/lit8 v11, v14, 0x1

    add-int/2addr v6, v11

    add-int/lit8 v6, v6, -0x19

    goto :goto_14

    :cond_29
    iget v4, v2, Lc/d/b/a/e/a/of;->e:I

    iget v6, v2, Lc/d/b/a/e/a/of;->h:I

    add-int/2addr v4, v6

    shr-int/lit8 v6, v11, 0x1

    add-int/2addr v4, v6

    add-int/lit8 v4, v4, -0x19

    iget v11, v2, Lc/d/b/a/e/a/of;->f:I

    goto :goto_13

    :cond_2a
    iget v4, v2, Lc/d/b/a/e/a/of;->e:I

    iget v6, v2, Lc/d/b/a/e/a/of;->h:I

    add-int/2addr v4, v6

    iget v11, v2, Lc/d/b/a/e/a/of;->f:I

    :goto_13
    iget v6, v2, Lc/d/b/a/e/a/of;->i:I

    add-int/2addr v6, v11

    :goto_14
    if-ltz v4, :cond_33

    add-int/2addr v4, v13

    if-gt v4, v10, :cond_33

    const/4 v4, 0x0

    aget v4, v5, v4

    if-lt v6, v4, :cond_33

    add-int/2addr v6, v13

    aget v4, v5, v7

    if-le v6, v4, :cond_2b

    goto :goto_1a

    :cond_2b
    new-array v4, v12, [I

    iget v5, v2, Lc/d/b/a/e/a/of;->e:I

    iget v6, v2, Lc/d/b/a/e/a/of;->h:I

    add-int/2addr v5, v6

    const/4 v6, 0x0

    aput v5, v4, v6

    iget v5, v2, Lc/d/b/a/e/a/of;->f:I

    iget v6, v2, Lc/d/b/a/e/a/of;->i:I

    add-int/2addr v5, v6

    aput v5, v4, v7

    goto :goto_1b

    :cond_2c
    iget-object v4, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    invoke-static {v4}, Lc/d/b/a/a/v/b/g1;->s(Landroid/app/Activity;)[I

    move-result-object v4

    iget-object v5, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    invoke-static {v5}, Lc/d/b/a/a/v/b/g1;->p(Landroid/app/Activity;)[I

    move-result-object v5

    const/4 v6, 0x0

    aget v4, v4, v6

    iget v6, v2, Lc/d/b/a/e/a/of;->e:I

    iget v10, v2, Lc/d/b/a/e/a/of;->h:I

    add-int/2addr v6, v10

    iget v10, v2, Lc/d/b/a/e/a/of;->f:I

    iget v11, v2, Lc/d/b/a/e/a/of;->i:I

    add-int/2addr v10, v11

    if-gez v6, :cond_2d

    const/4 v6, 0x0

    goto :goto_15

    :cond_2d
    iget v11, v2, Lc/d/b/a/e/a/of;->j:I

    add-int v14, v6, v11

    if-le v14, v4, :cond_2e

    sub-int v6, v4, v11

    :cond_2e
    :goto_15
    const/4 v4, 0x0

    aget v4, v5, v4

    if-ge v10, v4, :cond_2f

    move v10, v4

    goto :goto_16

    :cond_2f
    iget v4, v2, Lc/d/b/a/e/a/of;->g:I

    add-int v11, v10, v4

    aget v5, v5, v7

    if-le v11, v5, :cond_30

    sub-int v10, v5, v4

    :cond_30
    :goto_16
    new-array v4, v12, [I

    const/4 v5, 0x0

    aput v6, v4, v5

    aput v10, v4, v7

    goto :goto_1b

    :cond_31
    :goto_17
    const-string v4, "Height is too small or too large."

    goto :goto_19

    :cond_32
    :goto_18
    const-string v4, "Width is too small or too large."

    :goto_19
    invoke-static {v4}, Lb/v/c;->t1(Ljava/lang/String;)V

    :cond_33
    :goto_1a
    const/4 v4, 0x0

    :goto_1b
    if-eqz v4, :cond_3e

    .line 30
    sget-object v5, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v5, v5, Lc/d/b/a/e/a/ct2;->a:Lc/d/b/a/e/a/im;

    .line 31
    iget-object v5, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    iget v6, v2, Lc/d/b/a/e/a/of;->j:I

    invoke-static {v5, v6}, Lc/d/b/a/e/a/im;->k(Landroid/content/Context;I)I

    move-result v5

    iget-object v6, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    iget v10, v2, Lc/d/b/a/e/a/of;->g:I

    invoke-static {v6, v10}, Lc/d/b/a/e/a/im;->k(Landroid/content/Context;I)I

    move-result v6

    iget-object v10, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    check-cast v10, Landroid/view/View;

    invoke-virtual {v10}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v10

    if-eqz v10, :cond_3d

    instance-of v11, v10, Landroid/view/ViewGroup;

    if-eqz v11, :cond_3d

    check-cast v10, Landroid/view/ViewGroup;

    iget-object v11, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    check-cast v11, Landroid/view/View;

    invoke-virtual {v10, v11}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object v11, v2, Lc/d/b/a/e/a/of;->r:Landroid/widget/PopupWindow;

    if-nez v11, :cond_34

    iput-object v10, v2, Lc/d/b/a/e/a/of;->t:Landroid/view/ViewGroup;

    iget-object v10, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    move-object v11, v10

    check-cast v11, Landroid/view/View;

    invoke-virtual {v11, v7}, Landroid/view/View;->setDrawingCacheEnabled(Z)V

    move-object v11, v10

    check-cast v11, Landroid/view/View;

    invoke-virtual {v11}, Landroid/view/View;->getDrawingCache()Landroid/graphics/Bitmap;

    move-result-object v11

    invoke-static {v11}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v11

    check-cast v10, Landroid/view/View;

    const/4 v14, 0x0

    invoke-virtual {v10, v14}, Landroid/view/View;->setDrawingCacheEnabled(Z)V

    new-instance v10, Landroid/widget/ImageView;

    iget-object v14, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    invoke-direct {v10, v14}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    iput-object v10, v2, Lc/d/b/a/e/a/of;->o:Landroid/widget/ImageView;

    invoke-virtual {v10, v11}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    iget-object v10, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    invoke-interface {v10}, Lc/d/b/a/e/a/ir;->q()Lc/d/b/a/e/a/ws;

    move-result-object v10

    iput-object v10, v2, Lc/d/b/a/e/a/of;->n:Lc/d/b/a/e/a/ws;

    iget-object v10, v2, Lc/d/b/a/e/a/of;->t:Landroid/view/ViewGroup;

    iget-object v11, v2, Lc/d/b/a/e/a/of;->o:Landroid/widget/ImageView;

    invoke-virtual {v10, v11}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    goto :goto_1c

    :cond_34
    invoke-virtual {v11}, Landroid/widget/PopupWindow;->dismiss()V

    :goto_1c
    new-instance v10, Landroid/widget/RelativeLayout;

    iget-object v11, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    invoke-direct {v10, v11}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    iput-object v10, v2, Lc/d/b/a/e/a/of;->s:Landroid/widget/RelativeLayout;

    const/4 v11, 0x0

    invoke-virtual {v10, v11}, Landroid/widget/RelativeLayout;->setBackgroundColor(I)V

    iget-object v10, v2, Lc/d/b/a/e/a/of;->s:Landroid/widget/RelativeLayout;

    new-instance v11, Landroid/view/ViewGroup$LayoutParams;

    invoke-direct {v11, v5, v6}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v10, v11}, Landroid/widget/RelativeLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object v10, v2, Lc/d/b/a/e/a/of;->s:Landroid/widget/RelativeLayout;

    new-instance v11, Landroid/widget/PopupWindow;

    const/4 v14, 0x0

    invoke-direct {v11, v10, v5, v6, v14}, Landroid/widget/PopupWindow;-><init>(Landroid/view/View;IIZ)V

    iput-object v11, v2, Lc/d/b/a/e/a/of;->r:Landroid/widget/PopupWindow;

    invoke-virtual {v11, v7}, Landroid/widget/PopupWindow;->setOutsideTouchable(Z)V

    iget-object v10, v2, Lc/d/b/a/e/a/of;->r:Landroid/widget/PopupWindow;

    invoke-virtual {v10, v7}, Landroid/widget/PopupWindow;->setTouchable(Z)V

    iget-object v10, v2, Lc/d/b/a/e/a/of;->r:Landroid/widget/PopupWindow;

    iget-boolean v11, v2, Lc/d/b/a/e/a/of;->d:Z

    xor-int/2addr v11, v7

    invoke-virtual {v10, v11}, Landroid/widget/PopupWindow;->setClippingEnabled(Z)V

    iget-object v10, v2, Lc/d/b/a/e/a/of;->s:Landroid/widget/RelativeLayout;

    iget-object v11, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    check-cast v11, Landroid/view/View;

    const/4 v14, -0x1

    invoke-virtual {v10, v11, v14, v14}, Landroid/widget/RelativeLayout;->addView(Landroid/view/View;II)V

    new-instance v10, Landroid/widget/LinearLayout;

    iget-object v11, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    invoke-direct {v10, v11}, Landroid/widget/LinearLayout;-><init>(Landroid/content/Context;)V

    iput-object v10, v2, Lc/d/b/a/e/a/of;->p:Landroid/widget/LinearLayout;

    new-instance v10, Landroid/widget/RelativeLayout$LayoutParams;

    iget-object v11, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    invoke-static {v11, v13}, Lc/d/b/a/e/a/im;->k(Landroid/content/Context;I)I

    move-result v11

    iget-object v14, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    invoke-static {v14, v13}, Lc/d/b/a/e/a/im;->k(Landroid/content/Context;I)I

    move-result v13

    invoke-direct {v10, v11, v13}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    iget-object v11, v2, Lc/d/b/a/e/a/of;->c:Ljava/lang/String;

    invoke-virtual {v11}, Ljava/lang/String;->hashCode()I

    move-result v13
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    sparse-switch v13, :sswitch_data_1

    goto :goto_1d

    :sswitch_6
    const-string v13, "top-center"

    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_35

    move v11, v7

    goto :goto_1e

    :sswitch_7
    const-string v13, "bottom-center"

    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_35

    move v11, v8

    goto :goto_1e

    :sswitch_8
    const-string v13, "bottom-right"

    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_35

    const/4 v11, 0x5

    goto :goto_1e

    :sswitch_9
    const-string v13, "bottom-left"

    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_35

    move v11, v9

    goto :goto_1e

    :sswitch_a
    const-string v13, "top-left"

    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_35

    const/4 v11, 0x0

    goto :goto_1e

    :sswitch_b
    const-string v13, "center"

    invoke-virtual {v11, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_35

    move v11, v12

    goto :goto_1e

    :cond_35
    :goto_1d
    const/4 v11, -0x1

    :goto_1e
    const/16 v13, 0xa

    const/16 v14, 0x9

    if-eqz v11, :cond_3a

    const/16 v15, 0xe

    if-eq v11, v7, :cond_39

    if-eq v11, v12, :cond_38

    const/16 v12, 0xc

    if-eq v11, v9, :cond_37

    if-eq v11, v8, :cond_36

    const/16 v14, 0xb

    const/4 v8, 0x5

    if-eq v11, v8, :cond_37

    goto :goto_1f

    :cond_36
    :try_start_5
    invoke-virtual {v10, v12}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    goto :goto_21

    :cond_37
    invoke-virtual {v10, v12}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    goto :goto_20

    :cond_38
    const/16 v8, 0xd

    invoke-virtual {v10, v8}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    goto :goto_22

    :cond_39
    invoke-virtual {v10, v13}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    goto :goto_21

    :cond_3a
    :goto_1f
    invoke-virtual {v10, v13}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    :goto_20
    move v15, v14

    :goto_21
    invoke-virtual {v10, v15}, Landroid/widget/RelativeLayout$LayoutParams;->addRule(I)V

    :goto_22
    iget-object v8, v2, Lc/d/b/a/e/a/of;->p:Landroid/widget/LinearLayout;

    new-instance v9, Lc/d/b/a/e/a/nf;

    invoke-direct {v9, v2}, Lc/d/b/a/e/a/nf;-><init>(Lc/d/b/a/e/a/of;)V

    invoke-virtual {v8, v9}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v8, v2, Lc/d/b/a/e/a/of;->p:Landroid/widget/LinearLayout;

    const-string v9, "Close button"

    invoke-virtual {v8, v9}, Landroid/widget/LinearLayout;->setContentDescription(Ljava/lang/CharSequence;)V

    iget-object v8, v2, Lc/d/b/a/e/a/of;->s:Landroid/widget/RelativeLayout;

    iget-object v9, v2, Lc/d/b/a/e/a/of;->p:Landroid/widget/LinearLayout;

    invoke-virtual {v8, v9, v10}, Landroid/widget/RelativeLayout;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :try_start_6
    iget-object v8, v2, Lc/d/b/a/e/a/of;->r:Landroid/widget/PopupWindow;

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    iget-object v9, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    const/4 v10, 0x0

    aget v10, v4, v10

    invoke-static {v9, v10}, Lc/d/b/a/e/a/im;->k(Landroid/content/Context;I)I

    move-result v9

    iget-object v10, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    aget v11, v4, v7

    invoke-static {v10, v11}, Lc/d/b/a/e/a/im;->k(Landroid/content/Context;I)I

    move-result v10

    const/4 v11, 0x0

    invoke-virtual {v8, v0, v11, v9, v10}, Landroid/widget/PopupWindow;->showAtLocation(Landroid/view/View;III)V
    :try_end_6
    .catch Ljava/lang/RuntimeException; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :try_start_7
    aget v0, v4, v11

    aget v0, v4, v7

    iget-object v0, v2, Lc/d/b/a/e/a/of;->q:Lc/d/b/a/e/a/fk0;

    if-eqz v0, :cond_3b

    .line 32
    iget-object v0, v0, Lc/d/b/a/e/a/fk0;->a:Lc/d/b/a/e/a/gk0;

    .line 33
    iget-object v0, v0, Lc/d/b/a/e/a/gk0;->b:Lc/d/b/a/e/a/y50;

    .line 34
    sget-object v8, Lc/d/b/a/e/a/t50;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v0, v8}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    .line 35
    :cond_3b
    iget-object v0, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    invoke-static {v5, v6}, Lc/d/b/a/e/a/ws;->c(II)Lc/d/b/a/e/a/ws;

    move-result-object v5

    invoke-interface {v0, v5}, Lc/d/b/a/e/a/ir;->a0(Lc/d/b/a/e/a/ws;)V

    const/4 v0, 0x0

    aget v0, v4, v0

    aget v4, v4, v7

    iget-object v5, v2, Lc/d/b/a/e/a/of;->m:Landroid/app/Activity;

    invoke-static {v5}, Lc/d/b/a/a/v/b/g1;->p(Landroid/app/Activity;)[I

    move-result-object v5

    const/4 v6, 0x0

    aget v5, v5, v6

    sub-int/2addr v4, v5

    iget v5, v2, Lc/d/b/a/e/a/of;->j:I

    iget v6, v2, Lc/d/b/a/e/a/of;->g:I

    invoke-virtual {v2, v0, v4, v5, v6}, Lc/d/b/a/e/a/uf;->c(IIII)V

    const-string v0, "resized"

    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/uf;->d(Ljava/lang/String;)V

    goto :goto_25

    :catch_0
    move-exception v0

    const-string v4, "Cannot show popup window: "

    invoke-virtual {v0}, Ljava/lang/RuntimeException;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v5

    if-eqz v5, :cond_3c

    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_23

    :cond_3c
    new-instance v0, Ljava/lang/String;

    invoke-direct {v0, v4}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_23
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/uf;->b(Ljava/lang/String;)V

    iget-object v0, v2, Lc/d/b/a/e/a/of;->s:Landroid/widget/RelativeLayout;

    iget-object v4, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    check-cast v4, Landroid/view/View;

    invoke-virtual {v0, v4}, Landroid/widget/RelativeLayout;->removeView(Landroid/view/View;)V

    iget-object v0, v2, Lc/d/b/a/e/a/of;->t:Landroid/view/ViewGroup;

    if-eqz v0, :cond_42

    iget-object v4, v2, Lc/d/b/a/e/a/of;->o:Landroid/widget/ImageView;

    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    iget-object v0, v2, Lc/d/b/a/e/a/of;->t:Landroid/view/ViewGroup;

    iget-object v4, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    check-cast v4, Landroid/view/View;

    invoke-virtual {v0, v4}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    iget-object v0, v2, Lc/d/b/a/e/a/of;->l:Lc/d/b/a/e/a/ir;

    iget-object v2, v2, Lc/d/b/a/e/a/of;->n:Lc/d/b/a/e/a/ws;

    invoke-interface {v0, v2}, Lc/d/b/a/e/a/ir;->a0(Lc/d/b/a/e/a/ws;)V

    goto :goto_25

    :cond_3d
    const-string v0, "Webview is detached, probably in the middle of a resize or expand."

    goto/16 :goto_f

    :cond_3e
    const-string v0, "Resize location out of screen or close button is not visible."

    goto/16 :goto_f

    :cond_3f
    :goto_24
    const-string v0, "Activity context is not ready, cannot get window or decor view."

    goto/16 :goto_f

    :cond_40
    const-string v0, "Invalid width and height options. Cannot resize."

    goto/16 :goto_f

    :cond_41
    const-string v0, "Cannot resize an expanded banner."

    goto/16 :goto_f

    :cond_42
    :goto_25
    monitor-exit v3

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    throw v0

    .line 36
    :cond_43
    iget-object v0, v1, Lc/d/b/a/e/a/m8;->a:Lc/d/b/a/a/v/d;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lc/d/b/a/a/v/d;->b(Ljava/lang/String;)V

    return-void

    :cond_44
    iget-object v0, v1, Lc/d/b/a/e/a/m8;->c:Lc/d/b/a/e/a/fk0;

    .line 37
    iget-object v0, v0, Lc/d/b/a/e/a/fk0;->a:Lc/d/b/a/e/a/gk0;

    .line 38
    iget-object v0, v0, Lc/d/b/a/e/a/gk0;->l:Lc/d/b/a/e/a/t70;

    .line 39
    sget-object v2, Lc/d/b/a/e/a/s70;->a:Lc/d/b/a/e/a/p80;

    invoke-virtual {v0, v2}, Lc/d/b/a/e/a/q80;->K0(Lc/d/b/a/e/a/p80;)V

    return-void

    :cond_45
    const-string v3, "forceOrientation"

    .line 40
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const-string v6, "allowOrientationChange"

    invoke-interface {v0, v6}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_46

    const-string v6, "allowOrientationChange"

    invoke-interface {v0, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result v7

    :cond_46
    if-nez v2, :cond_47

    const-string v0, "AdWebView is null"

    invoke-static {v0}, Lb/v/c;->t1(Ljava/lang/String;)V

    return-void

    :cond_47
    const-string v0, "portrait"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_48

    move v4, v5

    goto :goto_26

    :cond_48
    const-string v0, "landscape"

    invoke-virtual {v0, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_49

    goto :goto_26

    :cond_49
    if-eqz v7, :cond_4a

    const/4 v4, -0x1

    goto :goto_26

    .line 41
    :cond_4a
    sget-object v0, Lc/d/b/a/a/v/u;->B:Lc/d/b/a/a/v/u;

    iget-object v0, v0, Lc/d/b/a/a/v/u;->e:Lc/d/b/a/a/v/b/d;

    .line 42
    invoke-virtual {v0}, Lc/d/b/a/a/v/b/d;->h()I

    move-result v4

    :goto_26
    invoke-interface {v2, v4}, Lc/d/b/a/e/a/ir;->T(I)V

    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x514d33ab -> :sswitch_5
        -0x3c587281 -> :sswitch_4
        -0x27103597 -> :sswitch_3
        0x455fe3fa -> :sswitch_2
        0x4ccee637 -> :sswitch_1
        0x68a23bcd -> :sswitch_0
    .end sparse-switch

    :sswitch_data_1
    .sparse-switch
        -0x514d33ab -> :sswitch_b
        -0x3c587281 -> :sswitch_a
        -0x27103597 -> :sswitch_9
        0x455fe3fa -> :sswitch_8
        0x4ccee637 -> :sswitch_7
        0x68a23bcd -> :sswitch_6
    .end sparse-switch
.end method
