.class public abstract Landroidx/work/impl/WorkDatabase;
.super Lb/s/f;
.source ""


# static fields
.field public static final j:J

.field public static final synthetic k:I


# direct methods
.method public static constructor <clinit>()V
    .locals 3

    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    sput-wide v0, Landroidx/work/impl/WorkDatabase;->j:J

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lb/s/f;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract l()Lb/a0/y/s/b;
.end method

.method public abstract m()Lb/a0/y/s/e;
.end method

.method public abstract n()Lb/a0/y/s/h;
.end method

.method public abstract o()Lb/a0/y/s/k;
.end method

.method public abstract p()Lb/a0/y/s/n;
.end method

.method public abstract q()Lb/a0/y/s/q;
.end method

.method public abstract r()Lb/a0/y/s/t;
.end method
