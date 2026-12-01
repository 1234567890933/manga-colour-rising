.class public final Lc/d/b/a/e/a/cp1;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/e/a/cp1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:I

.field public final c:I

.field public final d:Ljava/lang/String;

.field public final e:Ljava/lang/String;

.field public final f:I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/dp1;

    invoke-direct {v0}, Lc/d/b/a/e/a/dp1;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/cp1;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(IIILjava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput p1, p0, Lc/d/b/a/e/a/cp1;->b:I

    iput p2, p0, Lc/d/b/a/e/a/cp1;->c:I

    iput-object p4, p0, Lc/d/b/a/e/a/cp1;->d:Ljava/lang/String;

    iput-object p5, p0, Lc/d/b/a/e/a/cp1;->e:Ljava/lang/String;

    iput p3, p0, Lc/d/b/a/e/a/cp1;->f:I

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/e/a/nc2;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 1
    iget p1, p1, Lc/d/b/a/e/a/nc2;->b:I

    .line 2
    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, Lc/d/b/a/e/a/cp1;->b:I

    iput v0, p0, Lc/d/b/a/e/a/cp1;->c:I

    iput-object p2, p0, Lc/d/b/a/e/a/cp1;->d:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/e/a/cp1;->e:Ljava/lang/String;

    iput p1, p0, Lc/d/b/a/e/a/cp1;->f:I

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
    iget v0, p0, Lc/d/b/a/e/a/cp1;->b:I

    const v1, 0x40001

    .line 3
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 5
    iget v0, p0, Lc/d/b/a/e/a/cp1;->c:I

    const v1, 0x40002

    .line 6
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v0, 0x3

    .line 8
    iget-object v1, p0, Lc/d/b/a/e/a/cp1;->d:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-static {p1, v0, v1, v2}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v0, 0x4

    iget-object v1, p0, Lc/d/b/a/e/a/cp1;->e:Ljava/lang/String;

    invoke-static {p1, v0, v1, v2}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget v0, p0, Lc/d/b/a/e/a/cp1;->f:I

    const v1, 0x40005

    .line 9
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 11
    invoke-static {p1, p2}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
