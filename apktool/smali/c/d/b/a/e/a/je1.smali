.class public final synthetic Lc/d/b/a/e/a/je1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/ed1;


# instance fields
.field public final a:Lc/d/b/a/e/a/mi;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/mi;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/je1;->a:Lc/d/b/a/e/a/mi;

    iput-object p2, p0, Lc/d/b/a/e/a/je1;->b:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/je1;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/je1;->a:Lc/d/b/a/e/a/mi;

    iget-object v1, p0, Lc/d/b/a/e/a/je1;->b:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/a/je1;->c:Ljava/lang/String;

    check-cast p1, Lc/d/b/a/e/a/ij;

    new-instance v3, Lc/d/b/a/e/a/mj;

    move-object v4, v0

    check-cast v4, Lc/d/b/a/e/a/ki;

    .line 1
    iget-object v4, v4, Lc/d/b/a/e/a/ki;->b:Ljava/lang/String;

    .line 2
    check-cast v0, Lc/d/b/a/e/a/ki;

    .line 3
    iget v0, v0, Lc/d/b/a/e/a/ki;->c:I

    .line 4
    invoke-direct {v3, v4, v0}, Lc/d/b/a/e/a/mj;-><init>(Ljava/lang/String;I)V

    .line 5
    invoke-virtual {p1}, Lc/d/b/a/e/a/tc2;->X()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, v3}, Lc/d/b/a/e/a/vc2;->d(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-virtual {v0, v1}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    const/4 v1, 0x2

    invoke-virtual {p1, v1, v0}, Lc/d/b/a/e/a/tc2;->J1(ILandroid/os/Parcel;)V

    return-void
.end method
