.class public final Lc/d/b/a/b/i/z;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/b/i/z;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public b:Landroid/os/Bundle;

.field public c:[Lc/d/b/a/b/c;

.field public d:I

.field public e:Lc/d/b/a/b/i/c;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/b/i/a0;

    invoke-direct {v0}, Lc/d/b/a/b/i/a0;-><init>()V

    sput-object v0, Lc/d/b/a/b/i/z;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    return-void
.end method

.method public constructor <init>(Landroid/os/Bundle;[Lc/d/b/a/b/c;ILc/d/b/a/b/i/c;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput-object p1, p0, Lc/d/b/a/b/i/z;->b:Landroid/os/Bundle;

    iput-object p2, p0, Lc/d/b/a/b/i/z;->c:[Lc/d/b/a/b/c;

    iput p3, p0, Lc/d/b/a/b/i/z;->d:I

    iput-object p4, p0, Lc/d/b/a/b/i/z;->e:Lc/d/b/a/b/i/c;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    const/16 v0, 0x4f45

    .line 1
    invoke-static {p1, v0}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result v0

    const/4 v1, 0x1

    .line 2
    iget-object v2, p0, Lc/d/b/a/b/i/z;->b:Landroid/os/Bundle;

    const/4 v3, 0x0

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->Y(Landroid/os/Parcel;ILandroid/os/Bundle;Z)V

    const/4 v1, 0x2

    iget-object v2, p0, Lc/d/b/a/b/i/z;->c:[Lc/d/b/a/b/c;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->f0(Landroid/os/Parcel;I[Landroid/os/Parcelable;IZ)V

    iget v1, p0, Lc/d/b/a/b/i/z;->d:I

    const v2, 0x40003

    .line 3
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v1, 0x4

    .line 5
    iget-object v2, p0, Lc/d/b/a/b/i/z;->e:Lc/d/b/a/b/i/c;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    .line 6
    invoke-static {p1, v0}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
