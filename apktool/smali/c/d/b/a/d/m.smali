.class public final Lc/d/b/a/d/m;
.super Lc/d/b/a/e/c/a;
.source ""

# interfaces
.implements Landroid/os/IInterface;


# direct methods
.method public constructor <init>(Landroid/os/IBinder;)V
    .locals 1

    const-string v0, "com.google.android.gms.dynamite.IDynamiteLoaderV2"

    invoke-direct {p0, p1, v0}, Lc/d/b/a/e/c/a;-><init>(Landroid/os/IBinder;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final J1(Lc/d/b/a/c/a;Ljava/lang/String;ILc/d/b/a/c/a;)Lc/d/b/a/c/a;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/c/a;->h0()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lc/d/b/a/e/c/c;->b(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-virtual {v0, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    invoke-virtual {v0, p3}, Landroid/os/Parcel;->writeInt(I)V

    invoke-static {v0, p4}, Lc/d/b/a/e/c/c;->b(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/4 p1, 0x2

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/c/a;->X(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object p1

    invoke-static {p1}, Lc/a/a/a/a;->n(Landroid/os/Parcel;)Lc/d/b/a/c/a;

    move-result-object p1

    return-object p1
.end method

.method public final P1(Lc/d/b/a/c/a;Ljava/lang/String;ILc/d/b/a/c/a;)Lc/d/b/a/c/a;
    .locals 1

    invoke-virtual {p0}, Lc/d/b/a/e/c/a;->h0()Landroid/os/Parcel;

    move-result-object v0

    invoke-static {v0, p1}, Lc/d/b/a/e/c/c;->b(Landroid/os/Parcel;Landroid/os/IInterface;)V

    invoke-virtual {v0, p2}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    invoke-virtual {v0, p3}, Landroid/os/Parcel;->writeInt(I)V

    invoke-static {v0, p4}, Lc/d/b/a/e/c/c;->b(Landroid/os/Parcel;Landroid/os/IInterface;)V

    const/4 p1, 0x3

    invoke-virtual {p0, p1, v0}, Lc/d/b/a/e/c/a;->X(ILandroid/os/Parcel;)Landroid/os/Parcel;

    move-result-object p1

    invoke-static {p1}, Lc/a/a/a/a;->n(Landroid/os/Parcel;)Lc/d/b/a/c/a;

    move-result-object p1

    return-object p1
.end method
