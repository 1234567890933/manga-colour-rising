.class public Lb/m/b/n;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lb/t/a$b;


# instance fields
.field public final synthetic a:Lb/m/b/p;


# direct methods
.method public constructor <init>(Lb/m/b/p;)V
    .locals 0

    iput-object p1, p0, Lb/m/b/n;->a:Lb/m/b/p;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Landroid/os/Bundle;
    .locals 4

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    iget-object v1, p0, Lb/m/b/n;->a:Lb/m/b/p;

    .line 1
    :cond_0
    invoke-virtual {v1}, Lb/m/b/p;->p()Lb/m/b/c0;

    move-result-object v2

    sget-object v3, Lb/p/d$b;->d:Lb/p/d$b;

    invoke-static {v2, v3}, Lb/m/b/p;->q(Lb/m/b/c0;Lb/p/d$b;)Z

    move-result v2

    if-nez v2, :cond_0

    .line 2
    iget-object v1, p0, Lb/m/b/n;->a:Lb/m/b/p;

    iget-object v1, v1, Lb/m/b/p;->j:Lb/p/h;

    sget-object v2, Lb/p/d$a;->ON_STOP:Lb/p/d$a;

    invoke-virtual {v1, v2}, Lb/p/h;->d(Lb/p/d$a;)V

    iget-object v1, p0, Lb/m/b/n;->a:Lb/m/b/p;

    iget-object v1, v1, Lb/m/b/p;->i:Lb/m/b/x;

    .line 3
    iget-object v1, v1, Lb/m/b/x;->a:Lb/m/b/z;

    iget-object v1, v1, Lb/m/b/z;->e:Lb/m/b/c0;

    invoke-virtual {v1}, Lb/m/b/c0;->a0()Landroid/os/Parcelable;

    move-result-object v1

    if-eqz v1, :cond_1

    const-string v2, "android:support:fragments"

    .line 4
    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    :cond_1
    return-object v0
.end method
