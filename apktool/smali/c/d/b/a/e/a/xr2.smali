.class public final Lc/d/b/a/e/a/xr2;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/e/a/xr2;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:I

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public e:Lc/d/b/a/e/a/xr2;

.field public f:Landroid/os/IBinder;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/yr2;

    invoke-direct {v0}, Lc/d/b/a/e/a/yr2;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/xr2;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;Ljava/lang/String;Lc/d/b/a/e/a/xr2;Landroid/os/IBinder;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput p1, p0, Lc/d/b/a/e/a/xr2;->b:I

    iput-object p2, p0, Lc/d/b/a/e/a/xr2;->c:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/xr2;->d:Ljava/lang/String;

    iput-object p4, p0, Lc/d/b/a/e/a/xr2;->e:Lc/d/b/a/e/a/xr2;

    iput-object p5, p0, Lc/d/b/a/e/a/xr2;->f:Landroid/os/IBinder;

    return-void
.end method


# virtual methods
.method public final t()Lc/d/b/a/a/a;
    .locals 5

    iget-object v0, p0, Lc/d/b/a/e/a/xr2;->e:Lc/d/b/a/e/a/xr2;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    new-instance v1, Lc/d/b/a/a/a;

    iget v2, v0, Lc/d/b/a/e/a/xr2;->b:I

    iget-object v3, v0, Lc/d/b/a/e/a/xr2;->c:Ljava/lang/String;

    iget-object v0, v0, Lc/d/b/a/e/a/xr2;->d:Ljava/lang/String;

    invoke-direct {v1, v2, v3, v0}, Lc/d/b/a/a/a;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    move-object v0, v1

    :goto_0
    new-instance v1, Lc/d/b/a/a/a;

    iget v2, p0, Lc/d/b/a/e/a/xr2;->b:I

    iget-object v3, p0, Lc/d/b/a/e/a/xr2;->c:Ljava/lang/String;

    iget-object v4, p0, Lc/d/b/a/e/a/xr2;->d:Ljava/lang/String;

    invoke-direct {v1, v2, v3, v4, v0}, Lc/d/b/a/a/a;-><init>(ILjava/lang/String;Ljava/lang/String;Lc/d/b/a/a/a;)V

    return-object v1
.end method

.method public final u()Lc/d/b/a/a/l;
    .locals 11

    iget-object v0, p0, Lc/d/b/a/e/a/xr2;->e:Lc/d/b/a/e/a/xr2;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move-object v9, v1

    goto :goto_0

    :cond_0
    new-instance v2, Lc/d/b/a/a/a;

    iget v3, v0, Lc/d/b/a/e/a/xr2;->b:I

    iget-object v4, v0, Lc/d/b/a/e/a/xr2;->c:Ljava/lang/String;

    iget-object v0, v0, Lc/d/b/a/e/a/xr2;->d:Ljava/lang/String;

    invoke-direct {v2, v3, v4, v0}, Lc/d/b/a/a/a;-><init>(ILjava/lang/String;Ljava/lang/String;)V

    move-object v9, v2

    :goto_0
    new-instance v0, Lc/d/b/a/a/l;

    iget v6, p0, Lc/d/b/a/e/a/xr2;->b:I

    iget-object v7, p0, Lc/d/b/a/e/a/xr2;->c:Ljava/lang/String;

    iget-object v8, p0, Lc/d/b/a/e/a/xr2;->d:Ljava/lang/String;

    iget-object v2, p0, Lc/d/b/a/e/a/xr2;->f:Landroid/os/IBinder;

    if-nez v2, :cond_1

    move-object v3, v1

    goto :goto_1

    :cond_1
    const-string v3, "com.google.android.gms.ads.internal.client.IResponseInfo"

    invoke-interface {v2, v3}, Landroid/os/IBinder;->queryLocalInterface(Ljava/lang/String;)Landroid/os/IInterface;

    move-result-object v3

    instance-of v4, v3, Lc/d/b/a/e/a/x0;

    if-eqz v4, :cond_2

    check-cast v3, Lc/d/b/a/e/a/x0;

    goto :goto_1

    :cond_2
    new-instance v3, Lc/d/b/a/e/a/w0;

    invoke-direct {v3, v2}, Lc/d/b/a/e/a/w0;-><init>(Landroid/os/IBinder;)V

    :goto_1
    if-eqz v3, :cond_3

    .line 1
    new-instance v1, Lc/d/b/a/a/p;

    invoke-direct {v1, v3}, Lc/d/b/a/a/p;-><init>(Lc/d/b/a/e/a/x0;)V

    :cond_3
    move-object v10, v1

    move-object v5, v0

    .line 2
    invoke-direct/range {v5 .. v10}, Lc/d/b/a/a/l;-><init>(ILjava/lang/String;Ljava/lang/String;Lc/d/b/a/a/a;Lc/d/b/a/a/p;)V

    return-object v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    const/16 v0, 0x4f45

    .line 1
    invoke-static {p1, v0}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result v0

    .line 2
    iget v1, p0, Lc/d/b/a/e/a/xr2;->b:I

    const v2, 0x40001

    .line 3
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v1, 0x2

    .line 5
    iget-object v2, p0, Lc/d/b/a/e/a/xr2;->c:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x3

    iget-object v2, p0, Lc/d/b/a/e/a/xr2;->d:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x4

    iget-object v2, p0, Lc/d/b/a/e/a/xr2;->e:Lc/d/b/a/e/a/xr2;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    const/4 p2, 0x5

    iget-object v1, p0, Lc/d/b/a/e/a/xr2;->f:Landroid/os/IBinder;

    invoke-static {p1, p2, v1, v3}, Lb/v/c;->a0(Landroid/os/Parcel;ILandroid/os/IBinder;Z)V

    .line 6
    invoke-static {p1, v0}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
