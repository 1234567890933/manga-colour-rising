.class public final Lc/d/b/a/e/a/b5;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/e/a/b5;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public final b:I

.field public final c:Z

.field public final d:I

.field public final e:Z

.field public final f:I

.field public final g:Lc/d/b/a/e/a/d2;

.field public final h:Z

.field public final i:I


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/e/a/c5;

    invoke-direct {v0}, Lc/d/b/a/e/a/c5;-><init>()V

    sput-object v0, Lc/d/b/a/e/a/b5;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(IZIZILc/d/b/a/e/a/d2;ZI)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput p1, p0, Lc/d/b/a/e/a/b5;->b:I

    iput-boolean p2, p0, Lc/d/b/a/e/a/b5;->c:Z

    iput p3, p0, Lc/d/b/a/e/a/b5;->d:I

    iput-boolean p4, p0, Lc/d/b/a/e/a/b5;->e:Z

    iput p5, p0, Lc/d/b/a/e/a/b5;->f:I

    iput-object p6, p0, Lc/d/b/a/e/a/b5;->g:Lc/d/b/a/e/a/d2;

    iput-boolean p7, p0, Lc/d/b/a/e/a/b5;->h:Z

    iput p8, p0, Lc/d/b/a/e/a/b5;->i:I

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/a/t/d;)V
    .locals 9

    .line 1
    iget-boolean v2, p1, Lc/d/b/a/a/t/d;->a:Z

    .line 2
    iget v3, p1, Lc/d/b/a/a/t/d;->b:I

    .line 3
    iget-boolean v4, p1, Lc/d/b/a/a/t/d;->d:Z

    .line 4
    iget v5, p1, Lc/d/b/a/a/t/d;->e:I

    .line 5
    iget-object v0, p1, Lc/d/b/a/a/t/d;->f:Lc/d/b/a/a/r;

    if-eqz v0, :cond_0

    .line 6
    new-instance v1, Lc/d/b/a/e/a/d2;

    invoke-direct {v1, v0}, Lc/d/b/a/e/a/d2;-><init>(Lc/d/b/a/a/r;)V

    move-object v6, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    move-object v6, v0

    :goto_0
    const/4 v1, 0x4

    .line 7
    iget-boolean v7, p1, Lc/d/b/a/a/t/d;->g:Z

    .line 8
    iget v8, p1, Lc/d/b/a/a/t/d;->c:I

    move-object v0, p0

    .line 9
    invoke-direct/range {v0 .. v8}, Lc/d/b/a/e/a/b5;-><init>(IZIZILc/d/b/a/e/a/d2;ZI)V

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 4

    const/16 v0, 0x4f45

    .line 1
    invoke-static {p1, v0}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result v0

    .line 2
    iget v1, p0, Lc/d/b/a/e/a/b5;->b:I

    const v2, 0x40001

    .line 3
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 5
    iget-boolean v1, p0, Lc/d/b/a/e/a/b5;->c:Z

    const v2, 0x40002

    .line 6
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 8
    iget v1, p0, Lc/d/b/a/e/a/b5;->d:I

    const v2, 0x40003

    .line 9
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 10
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 11
    iget-boolean v1, p0, Lc/d/b/a/e/a/b5;->e:Z

    const v2, 0x40004

    .line 12
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 14
    iget v1, p0, Lc/d/b/a/e/a/b5;->f:I

    const v2, 0x40005

    .line 15
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 16
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v1, 0x6

    .line 17
    iget-object v2, p0, Lc/d/b/a/e/a/b5;->g:Lc/d/b/a/e/a/d2;

    const/4 v3, 0x0

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-boolean p2, p0, Lc/d/b/a/e/a/b5;->h:Z

    const v1, 0x40007

    .line 18
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 19
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 20
    iget p2, p0, Lc/d/b/a/e/a/b5;->i:I

    const v1, 0x40008

    .line 21
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    .line 22
    invoke-virtual {p1, p2}, Landroid/os/Parcel;->writeInt(I)V

    .line 23
    invoke-static {p1, v0}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
