.class public final Lc/d/b/a/e/a/ep1;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/e/a/ep1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:I

.field public final c:[B

.field public final d:I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/fp1;

    invoke-direct {v0}, Lc/d/b/a/e/a/fp1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/ep1;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1, v0}, Lc/d/b/a/e/a/ep1;-><init>(I[BI)V

    return-void
.end method

.method public constructor <init>(I[BI)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput p1, p0, Lc/d/b/a/e/a/ep1;->b:I

    if-nez p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    array-length p1, p2

    invoke-static {p2, p1}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lc/d/b/a/e/a/ep1;->c:[B

    iput p3, p0, Lc/d/b/a/e/a/ep1;->d:I

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    const/16 p2, 0x4f45

    .line 1
    invoke-static {p1, p2}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result p2

    .line 2
    iget v0, p0, Lc/d/b/a/e/a/ep1;->b:I

    const v1, 0x40001

    .line 3
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v0, 0x2

    .line 5
    iget-object v1, p0, Lc/d/b/a/e/a/ep1;->c:[B

    const/4 v2, 0x0

    invoke-static {p1, v0, v1, v2}, Lb/v/c;->Z(Landroid/os/Parcel;I[BZ)V

    iget v0, p0, Lc/d/b/a/e/a/ep1;->d:I

    const v1, 0x40003

    .line 6
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 8
    invoke-static {p1, p2}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
