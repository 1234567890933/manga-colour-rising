.class public final Lc/d/b/a/f/b/na;
.super Lc/d/b/a/b/i/k/a;
.source ""


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lc/d/b/a/f/b/na;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Lc/d/b/a/f/b/v9;

.field public e:J

.field public f:Z

.field public g:Ljava/lang/String;

.field public h:Lc/d/b/a/f/b/p;

.field public i:J

.field public j:Lc/d/b/a/f/b/p;

.field public k:J

.field public l:Lc/d/b/a/f/b/p;


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/d/b/a/f/b/ma;

    invoke-direct {v0}, Lc/d/b/a/f/b/ma;-><init>()V

    sput-object v0, Lc/d/b/a/f/b/na;->CREATOR:Landroid/os/Parcelable$Creator;

    return-void
.end method

.method public constructor <init>(Lc/d/b/a/f/b/na;)V
    .locals 2

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    .line 1
    iget-object v0, p1, Lc/d/b/a/f/b/na;->b:Ljava/lang/String;

    iput-object v0, p0, Lc/d/b/a/f/b/na;->b:Ljava/lang/String;

    iget-object v0, p1, Lc/d/b/a/f/b/na;->c:Ljava/lang/String;

    iput-object v0, p0, Lc/d/b/a/f/b/na;->c:Ljava/lang/String;

    iget-object v0, p1, Lc/d/b/a/f/b/na;->d:Lc/d/b/a/f/b/v9;

    iput-object v0, p0, Lc/d/b/a/f/b/na;->d:Lc/d/b/a/f/b/v9;

    iget-wide v0, p1, Lc/d/b/a/f/b/na;->e:J

    iput-wide v0, p0, Lc/d/b/a/f/b/na;->e:J

    iget-boolean v0, p1, Lc/d/b/a/f/b/na;->f:Z

    iput-boolean v0, p0, Lc/d/b/a/f/b/na;->f:Z

    iget-object v0, p1, Lc/d/b/a/f/b/na;->g:Ljava/lang/String;

    iput-object v0, p0, Lc/d/b/a/f/b/na;->g:Ljava/lang/String;

    iget-object v0, p1, Lc/d/b/a/f/b/na;->h:Lc/d/b/a/f/b/p;

    iput-object v0, p0, Lc/d/b/a/f/b/na;->h:Lc/d/b/a/f/b/p;

    iget-wide v0, p1, Lc/d/b/a/f/b/na;->i:J

    iput-wide v0, p0, Lc/d/b/a/f/b/na;->i:J

    iget-object v0, p1, Lc/d/b/a/f/b/na;->j:Lc/d/b/a/f/b/p;

    iput-object v0, p0, Lc/d/b/a/f/b/na;->j:Lc/d/b/a/f/b/p;

    iget-wide v0, p1, Lc/d/b/a/f/b/na;->k:J

    iput-wide v0, p0, Lc/d/b/a/f/b/na;->k:J

    iget-object p1, p1, Lc/d/b/a/f/b/na;->l:Lc/d/b/a/f/b/p;

    iput-object p1, p0, Lc/d/b/a/f/b/na;->l:Lc/d/b/a/f/b/p;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Lc/d/b/a/f/b/v9;JZLjava/lang/String;Lc/d/b/a/f/b/p;JLc/d/b/a/f/b/p;JLc/d/b/a/f/b/p;)V
    .locals 0

    invoke-direct {p0}, Lc/d/b/a/b/i/k/a;-><init>()V

    iput-object p1, p0, Lc/d/b/a/f/b/na;->b:Ljava/lang/String;

    iput-object p2, p0, Lc/d/b/a/f/b/na;->c:Ljava/lang/String;

    iput-object p3, p0, Lc/d/b/a/f/b/na;->d:Lc/d/b/a/f/b/v9;

    iput-wide p4, p0, Lc/d/b/a/f/b/na;->e:J

    iput-boolean p6, p0, Lc/d/b/a/f/b/na;->f:Z

    iput-object p7, p0, Lc/d/b/a/f/b/na;->g:Ljava/lang/String;

    iput-object p8, p0, Lc/d/b/a/f/b/na;->h:Lc/d/b/a/f/b/p;

    iput-wide p9, p0, Lc/d/b/a/f/b/na;->i:J

    iput-object p11, p0, Lc/d/b/a/f/b/na;->j:Lc/d/b/a/f/b/p;

    iput-wide p12, p0, Lc/d/b/a/f/b/na;->k:J

    iput-object p14, p0, Lc/d/b/a/f/b/na;->l:Lc/d/b/a/f/b/p;

    return-void
.end method


# virtual methods
.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 5

    const/16 v0, 0x4f45

    .line 1
    invoke-static {p1, v0}, Lb/v/c;->D0(Landroid/os/Parcel;I)I

    move-result v0

    const/4 v1, 0x2

    .line 2
    iget-object v2, p0, Lc/d/b/a/f/b/na;->b:Ljava/lang/String;

    const/4 v3, 0x0

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x3

    iget-object v2, p0, Lc/d/b/a/f/b/na;->c:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/4 v1, 0x4

    iget-object v2, p0, Lc/d/b/a/f/b/na;->d:Lc/d/b/a/f/b/v9;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-wide v1, p0, Lc/d/b/a/f/b/na;->e:J

    const v4, 0x80005

    .line 3
    invoke-virtual {p1, v4}, Landroid/os/Parcel;->writeInt(I)V

    .line 4
    invoke-virtual {p1, v1, v2}, Landroid/os/Parcel;->writeLong(J)V

    .line 5
    iget-boolean v1, p0, Lc/d/b/a/f/b/na;->f:Z

    const v2, 0x40006

    .line 6
    invoke-virtual {p1, v2}, Landroid/os/Parcel;->writeInt(I)V

    .line 7
    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInt(I)V

    const/4 v1, 0x7

    .line 8
    iget-object v2, p0, Lc/d/b/a/f/b/na;->g:Ljava/lang/String;

    invoke-static {p1, v1, v2, v3}, Lb/v/c;->c0(Landroid/os/Parcel;ILjava/lang/String;Z)V

    const/16 v1, 0x8

    iget-object v2, p0, Lc/d/b/a/f/b/na;->h:Lc/d/b/a/f/b/p;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-wide v1, p0, Lc/d/b/a/f/b/na;->i:J

    const v4, 0x80009

    .line 9
    invoke-virtual {p1, v4}, Landroid/os/Parcel;->writeInt(I)V

    .line 10
    invoke-virtual {p1, v1, v2}, Landroid/os/Parcel;->writeLong(J)V

    const/16 v1, 0xa

    .line 11
    iget-object v2, p0, Lc/d/b/a/f/b/na;->j:Lc/d/b/a/f/b/p;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    iget-wide v1, p0, Lc/d/b/a/f/b/na;->k:J

    const v4, 0x8000b

    .line 12
    invoke-virtual {p1, v4}, Landroid/os/Parcel;->writeInt(I)V

    .line 13
    invoke-virtual {p1, v1, v2}, Landroid/os/Parcel;->writeLong(J)V

    const/16 v1, 0xc

    .line 14
    iget-object v2, p0, Lc/d/b/a/f/b/na;->l:Lc/d/b/a/f/b/p;

    invoke-static {p1, v1, v2, p2, v3}, Lb/v/c;->b0(Landroid/os/Parcel;ILandroid/os/Parcelable;IZ)V

    .line 15
    invoke-static {p1, v0}, Lb/v/c;->X0(Landroid/os/Parcel;I)V

    return-void
.end method
