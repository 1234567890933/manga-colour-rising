.class public final Lc/d/b/a/e/a/b9;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/e/a/b9;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:Z

.field public final c:Ljava/lang/String;

.field public final d:I

.field public final e:[B

.field public final f:[Ljava/lang/String;

.field public final g:[Ljava/lang/String;

.field public final h:Z

.field public final i:J


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/c9;

    invoke-direct {v0}, Lc/d/b/a/e/a/c9;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/b9;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(ZLjava/lang/String;I[B[Ljava/lang/String;[Ljava/lang/String;ZJ)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput-boolean p1, p0, Lc/d/b/a/e/a/b9;->b:Z

    iput-object p2, p0, Lc/d/b/a/e/a/b9;->c:Ljava/lang/String;

    iput p3, p0, Lc/d/b/a/e/a/b9;->d:I

    iput-object p4, p0, Lc/d/b/a/e/a/b9;->e:[B

    iput-object p5, p0, Lc/d/b/a/e/a/b9;->f:[Ljava/lang/String;

    iput-object p6, p0, Lc/d/b/a/e/a/b9;->g:[Ljava/lang/String;

    iput-boolean p7, p0, Lc/d/b/a/e/a/b9;->h:Z

    iput-wide p8, p0, Lc/d/b/a/e/a/b9;->i:J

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
    iget-boolean v0, p0, Lc/d/b/a/e/a/b9;->b:Z

    const v1, 0x40001

    .line 3
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v0, 0x2

    .line 5
    iget-object v1, p0, Lc/d/b/a/e/a/b9;->c:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-static {p1, v0, v1, v2}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget v0, p0, Lc/d/b/a/e/a/b9;->d:I

    const v1, 0x40003

    .line 6
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v0, 0x4

    .line 8
    iget-object v1, p0, Lc/d/b/a/e/a/b9;->e:[B

    invoke-static {p1, v0, v1, v2}, Lb/v/c;->Z(Landroid/os/Parcel;I[BZ)V

    const/4 v0, 0x5

    iget-object v1, p0, Lc/d/b/a/e/a/b9;->f:[Ljava/lang/String;

    invoke-static {p1, v0, v1, v2}, Lb/v/c;->d0(Landroid/os/Parcel;I[Ljava/lang/String;Z)V

    const/4 v0, 0x6

    iget-object v1, p0, Lc/d/b/a/e/a/b9;->g:[Ljava/lang/String;

    invoke-static {p1, v0, v1, v2}, Lb/v/c;->d0(Landroid/os/Parcel;I[Ljava/lang/String;Z)V

    iget-boolean v0, p0, Lc/d/b/a/e/a/b9;->h:Z

    const v1, 0x40007

    .line 9
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 10
    invoke-virtual {p1, v0}, Landroid/os/Parcel;->writeInt(I)V

    .line 11
    iget-wide v0, p0, Lc/d/b/a/e/a/b9;->i:J

    const v2, 0x80008

    .line 12
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    invoke-virtual {p1, v0, v1}, Landroid/os/Parcel;->writeLong(J)V

    .line 14
    invoke-static {p1, p2}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
