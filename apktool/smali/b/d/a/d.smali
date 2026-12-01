.class public abstract Lb/d/a/d;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Landroid/content/ServiceConnection;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 5

    new-instance v0, Lb/d/a/d$a;

    .line 1
    sget v1, La/a/a/b$a;->b:I

    const/4 v1, 0x0

    if-nez p2, :cond_0

    move-object v2, v1

    goto :goto_0

    :cond_0
    const-string v2, "android.support.customtabs.ICustomTabsService"

    invoke-interface {p2, v2}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v2

    if-eqz v2, :cond_1

    instance-of v3, v2, La/a/a/b;

    if-eqz v3, :cond_1

    check-cast v2, La/a/a/b;

    goto :goto_0

    :cond_1
    new-instance v2, La/a/a/b$a$a;

    invoke-direct {v2, p2}, La/a/a/b$a$a;-><init>(Landroid/os/IBinder;)V

    .line 2
    :goto_0
    invoke-direct {v0, p0, v2, p1}, Lb/d/a/d$a;-><init>(Lb/d/a/d;La/a/a/b;Landroid/content/ComponentName;)V

    move-object p1, p0

    check-cast p1, Lc/d/b/a/e/a/x92;

    .line 3
    iget-object p1, p1, Lc/d/b/a/e/a/x92;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lc/d/b/a/e/a/q3;

    if-eqz p1, :cond_8

    .line 4
    iput-object v0, p1, Lc/d/b/a/e/a/q3;->b:Lb/d/a/b;

    .line 5
    :try_start_0
    iget-object p2, v0, Lb/d/a/b;->a:La/a/a/b;

    const-wide/16 v2, 0x0

    invoke-interface {p2, v2, v3}, La/a/a/b;->b3(J)Z
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    :catch_0
    iget-object p1, p1, Lc/d/b/a/e/a/q3;->d:Lc/d/b/a/e/a/p3;

    if-eqz p1, :cond_8

    check-cast p1, Lc/d/b/a/a/v/b/a1;

    .line 7
    iget-object p2, p1, Lc/d/b/a/a/v/b/a1;->a:Lc/d/b/a/e/a/q3;

    .line 8
    iget-object v0, p2, Lc/d/b/a/e/a/q3;->b:Lb/d/a/b;

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    iget-object v2, p2, Lc/d/b/a/e/a/q3;->a:Lb/d/a/e;

    if-nez v2, :cond_4

    .line 9
    new-instance v2, Lb/d/a/a;

    invoke-direct {v2, v0}, Lb/d/a/a;-><init>(Lb/d/a/b;)V

    :try_start_1
    iget-object v3, v0, Lb/d/a/b;->a:La/a/a/b;

    invoke-interface {v3, v2}, La/a/a/b;->Y0(La/a/a/a;)Z

    move-result v3
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    if-nez v3, :cond_3

    goto :goto_1

    :cond_3
    new-instance v3, Lb/d/a/e;

    iget-object v4, v0, Lb/d/a/b;->a:La/a/a/b;

    iget-object v0, v0, Lb/d/a/b;->b:Landroid/content/ComponentName;

    invoke-direct {v3, v4, v2, v0}, Lb/d/a/e;-><init>(La/a/a/b;La/a/a/a;Landroid/content/ComponentName;)V

    goto :goto_2

    :catch_1
    :goto_1
    move-object v3, v1

    .line 10
    :goto_2
    iput-object v3, p2, Lc/d/b/a/e/a/q3;->a:Lb/d/a/e;

    :cond_4
    iget-object p2, p2, Lc/d/b/a/e/a/q3;->a:Lb/d/a/e;

    .line 11
    new-instance v0, Landroid/content/Intent;

    const-string v2, "android.intent.action.VIEW"

    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const/4 v2, 0x1

    if-eqz p2, :cond_5

    .line 12
    iget-object v3, p2, Lb/d/a/e;->c:Landroid/content/ComponentName;

    .line 13
    invoke-virtual {v3}, Landroid/content/ComponentName;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    :cond_5
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    if-nez p2, :cond_6

    move-object p2, v1

    goto :goto_3

    .line 14
    :cond_6
    iget-object p2, p2, Lb/d/a/e;->b:La/a/a/a;

    check-cast p2, La/a/a/a$a;

    .line 15
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_3
    const-string v4, "android.support.customtabs.extra.SESSION"

    .line 16
    invoke-virtual {v3, v4, p2}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 17
    invoke-virtual {v0, v3}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    const-string p2, "android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS"

    .line 18
    invoke-virtual {v0, p2, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 19
    iget-object p2, p1, Lc/d/b/a/a/v/b/a1;->b:Landroid/content/Context;

    iget-object v2, p1, Lc/d/b/a/a/v/b/a1;->c:Landroid/net/Uri;

    .line 20
    invoke-virtual {v0, v2}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    .line 21
    sget-object v2, Lb/i/c/a;->a:Ljava/lang/Object;

    invoke-static {p2, v0, v1}, Lb/i/c/a$a;->b(Landroid/content/Context;Landroid/content/Intent;Landroid/os/Bundle;)V

    .line 22
    iget-object p2, p1, Lc/d/b/a/a/v/b/a1;->a:Lc/d/b/a/e/a/q3;

    iget-object p1, p1, Lc/d/b/a/a/v/b/a1;->b:Landroid/content/Context;

    check-cast p1, Landroid/app/Activity;

    .line 23
    iget-object v0, p2, Lc/d/b/a/e/a/q3;->c:Lb/d/a/d;

    if-nez v0, :cond_7

    goto :goto_4

    :cond_7
    invoke-virtual {p1, v0}, Landroid/app/Activity;->unbindService(Landroid/content/ServiceConnection;)V

    iput-object v1, p2, Lc/d/b/a/e/a/q3;->b:Lb/d/a/b;

    iput-object v1, p2, Lc/d/b/a/e/a/q3;->a:Lb/d/a/e;

    iput-object v1, p2, Lc/d/b/a/e/a/q3;->c:Lb/d/a/d;

    :cond_8
    :goto_4
    return-void
.end method
