.class public final Lc/d/b/a/e/a/s1;
.super Lc/d/b/a/e/a/l;
.source ""


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/t1;


# direct methods
.method public synthetic constructor <init>(Lc/d/b/a/e/a/t1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/s1;->b:Lc/d/b/a/e/a/t1;

    invoke-direct {p0}, Lc/d/b/a/e/a/l;-><init>()V

    return-void
.end method


# virtual methods
.method public final T(Lc/d/b/a/e/a/ds2;)V
    .locals 1

    const-string p1, "This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date."

    .line 1
    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    sget-object p1, Lc/d/b/a/e/a/im;->b:Landroid/os/Handler;

    new-instance v0, Lc/d/b/a/e/a/r1;

    invoke-direct {v0, p0}, Lc/d/b/a/e/a/r1;-><init>(Lc/d/b/a/e/a/s1;)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final d()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final d1(Lc/d/b/a/e/a/ds2;I)V
    .locals 0

    const-string p1, "This app is using a lightweight version of the Google Mobile Ads SDK that requires the latest Google Play services to be installed, but Google Play services is either missing or out of date."

    invoke-static {p1}, Lb/v/c;->n1(Ljava/lang/String;)V

    sget-object p1, Lc/d/b/a/e/a/im;->b:Landroid/os/Handler;

    new-instance p2, Lc/d/b/a/e/a/r1;

    invoke-direct {p2, p0}, Lc/d/b/a/e/a/r1;-><init>(Lc/d/b/a/e/a/s1;)V

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final g()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
